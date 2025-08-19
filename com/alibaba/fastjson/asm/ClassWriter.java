package com.alibaba.fastjson.asm;

import com.bytedance.memoryx.StringBuilderCache;

/* loaded from: classes49.dex */
public class ClassWriter {
    public int access;
    public FieldWriter firstField;
    public MethodWriter firstMethod;
    public int index;
    public int interfaceCount;
    public int[] interfaces;
    public Item[] items;
    public final Item key;
    public final Item key2;
    public final Item key3;
    public FieldWriter lastField;
    public MethodWriter lastMethod;
    public int name;
    public final ByteVector pool;
    public int superName;
    public String thisName;
    public int threshold;
    public Item[] typeTable;
    public int version;

    public ClassWriter() {
        this(0);
    }

    public byte[] toByteArray() {
        int size = (this.interfaceCount * 2) + 24;
        int i = 0;
        for (FieldWriter fieldWriter = this.firstField; fieldWriter != null; fieldWriter = fieldWriter.next) {
            i++;
            size += fieldWriter.getSize();
        }
        int i2 = 0;
        for (MethodWriter methodWriter = this.firstMethod; methodWriter != null; methodWriter = methodWriter.next) {
            i2++;
            size += methodWriter.getSize();
        }
        ByteVector byteVector = new ByteVector(size + this.pool.length);
        byteVector.putInt(-889275714);
        byteVector.putInt(this.version);
        byteVector.putShort(this.index);
        ByteVector byteVector2 = this.pool;
        byteVector.putByteArray(byteVector2.data, 0, byteVector2.length);
        byteVector.putShort(this.access & (-393217));
        byteVector.putShort(this.name);
        byteVector.putShort(this.superName);
        byteVector.putShort(this.interfaceCount);
        for (int i3 = 0; i3 < this.interfaceCount; i3++) {
            byteVector.putShort(this.interfaces[i3]);
        }
        byteVector.putShort(i);
        for (FieldWriter fieldWriter2 = this.firstField; fieldWriter2 != null; fieldWriter2 = fieldWriter2.next) {
            fieldWriter2.put(byteVector);
        }
        byteVector.putShort(i2);
        for (MethodWriter methodWriter2 = this.firstMethod; methodWriter2 != null; methodWriter2 = methodWriter2.next) {
            methodWriter2.put(byteVector);
        }
        byteVector.putShort(0);
        return byteVector.data;
    }

    private Item get(Item item) {
        Item[] itemArr = this.items;
        Item item2 = itemArr[item.hashCode % itemArr.length];
        while (item2 != null && (item2.type != item.type || !item.isEqualTo(item2))) {
            item2 = item2.next;
        }
        return item2;
    }

    public ClassWriter(int i) {
        this.index = 1;
        this.pool = new ByteVector();
        this.items = new Item[256];
        this.threshold = (int) (r0.length * 0.75d);
        this.key = new Item();
        this.key2 = new Item();
        this.key3 = new Item();
    }

    private Item newString(String str) {
        this.key2.set(8, str, null, null);
        Item item = get(this.key2);
        if (item == null) {
            this.pool.put12(8, newUTF8(str));
            int i = this.index;
            this.index = i + 1;
            Item item2 = new Item(i, this.key2);
            put(item2);
            return item2;
        }
        return item;
    }

    private void put(Item item) {
        if (this.index > this.threshold) {
            int length = this.items.length;
            int i = (length * 2) + 1;
            Item[] itemArr = new Item[i];
            for (int i2 = length - 1; i2 >= 0; i2--) {
                Item item2 = this.items[i2];
                while (item2 != null) {
                    int i3 = item2.hashCode % i;
                    Item item3 = item2.next;
                    item2.next = itemArr[i3];
                    itemArr[i3] = item2;
                    item2 = item3;
                }
            }
            this.items = itemArr;
            this.threshold = (int) (i * 0.75d);
        }
        int i4 = item.hashCode;
        Item[] itemArr2 = this.items;
        int length2 = i4 % itemArr2.length;
        item.next = itemArr2[length2];
        itemArr2[length2] = item;
    }

    public Item newClassItem(String str) {
        this.key2.set(7, str, null, null);
        Item item = get(this.key2);
        if (item == null) {
            this.pool.put12(7, newUTF8(str));
            int i = this.index;
            this.index = i + 1;
            Item item2 = new Item(i, this.key2);
            put(item2);
            return item2;
        }
        return item;
    }

    public int newUTF8(String str) {
        this.key.set(1, str, null, null);
        Item item = get(this.key);
        if (item == null) {
            ByteVector byteVector = this.pool;
            byteVector.putByte(1);
            byteVector.putUTF8(str);
            int i = this.index;
            this.index = i + 1;
            item = new Item(i, this.key);
            put(item);
        }
        return item.index;
    }

    public Item newConstItem(Object obj) {
        String descriptor;
        if (obj instanceof Integer) {
            int iIntValue = ((Integer) obj).intValue();
            this.key.set(iIntValue);
            Item item = get(this.key);
            if (item == null) {
                ByteVector byteVector = this.pool;
                byteVector.putByte(3);
                byteVector.putInt(iIntValue);
                int i = this.index;
                this.index = i + 1;
                Item item2 = new Item(i, this.key);
                put(item2);
                return item2;
            }
            return item;
        }
        if (obj instanceof String) {
            return newString((String) obj);
        }
        if (obj instanceof Type) {
            Type type = (Type) obj;
            if (type.sort == 10) {
                descriptor = type.getInternalName();
            } else {
                descriptor = type.getDescriptor();
            }
            return newClassItem(descriptor);
        }
        StringBuilder sb = StringBuilderCache.get();
        sb.append("value ");
        sb.append(obj);
        throw new IllegalArgumentException(StringBuilderCache.release(sb));
    }

    public Item newNameTypeItem(String str, String str2) {
        this.key2.set(12, str, str2, null);
        Item item = get(this.key2);
        if (item == null) {
            int iNewUTF8 = newUTF8(str);
            int iNewUTF82 = newUTF8(str2);
            ByteVector byteVector = this.pool;
            byteVector.put12(12, iNewUTF8);
            byteVector.putShort(iNewUTF82);
            int i = this.index;
            this.index = i + 1;
            Item item2 = new Item(i, this.key2);
            put(item2);
            return item2;
        }
        return item;
    }

    public Item newFieldItem(String str, String str2, String str3) {
        this.key3.set(9, str, str2, str3);
        Item item = get(this.key3);
        if (item == null) {
            int i = newClassItem(str).index;
            int i2 = newNameTypeItem(str2, str3).index;
            ByteVector byteVector = this.pool;
            byteVector.put12(9, i);
            byteVector.putShort(i2);
            int i3 = this.index;
            this.index = i3 + 1;
            Item item2 = new Item(i3, this.key3);
            put(item2);
            return item2;
        }
        return item;
    }

    public Item newMethodItem(String str, String str2, String str3, boolean z) {
        int i;
        if (z) {
            i = 11;
        } else {
            i = 10;
        }
        this.key3.set(i, str, str2, str3);
        Item item = get(this.key3);
        if (item == null) {
            int i2 = newClassItem(str).index;
            int i3 = newNameTypeItem(str2, str3).index;
            ByteVector byteVector = this.pool;
            byteVector.put12(i, i2);
            byteVector.putShort(i3);
            int i4 = this.index;
            this.index = i4 + 1;
            Item item2 = new Item(i4, this.key3);
            put(item2);
            return item2;
        }
        return item;
    }

    public void visit(int i, int i2, String str, String str2, String[] strArr) {
        int i3;
        this.version = i;
        this.access = i2;
        this.name = newClassItem(str).index;
        this.thisName = str;
        if (str2 == null) {
            i3 = 0;
        } else {
            i3 = newClassItem(str2).index;
        }
        this.superName = i3;
        if (strArr != null && strArr.length > 0) {
            int length = strArr.length;
            this.interfaceCount = length;
            this.interfaces = new int[length];
            for (int i4 = 0; i4 < this.interfaceCount; i4++) {
                this.interfaces[i4] = newClassItem(strArr[i4]).index;
            }
        }
    }
}

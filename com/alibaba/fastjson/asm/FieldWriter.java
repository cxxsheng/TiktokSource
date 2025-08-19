package com.alibaba.fastjson.asm;

/* loaded from: classes49.dex */
public final class FieldWriter {
    public final int access;
    public final int desc;
    public final int name;
    public FieldWriter next;

    public int getSize() {
        return 8;
    }

    public void visitEnd() {
    }

    public void put(ByteVector byteVector) {
        byteVector.putShort(this.access & (-393217));
        byteVector.putShort(this.name);
        byteVector.putShort(this.desc);
        byteVector.putShort(0);
    }

    public FieldWriter(ClassWriter classWriter, int i, String str, String str2) {
        if (classWriter.firstField == null) {
            classWriter.firstField = this;
        } else {
            classWriter.lastField.next = this;
        }
        classWriter.lastField = this;
        this.access = i;
        this.name = classWriter.newUTF8(str);
        this.desc = classWriter.newUTF8(str2);
    }
}

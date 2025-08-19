package com.alibaba.fastjson.asm;

/* loaded from: classes49.dex */
public class MethodWriter implements MethodVisitor {
    public int access;
    public ByteVector code = new ByteVector();
    public final ClassWriter cw;
    public final int desc;
    public int exceptionCount;
    public int[] exceptions;
    public int maxLocals;
    public int maxStack;
    public final int name;
    public MethodWriter next;

    @Override // com.alibaba.fastjson.asm.MethodVisitor
    public void visitEnd() {
    }

    public final int getSize() {
        int i;
        if (this.code.length > 0) {
            this.cw.newUTF8("Code");
            i = this.code.length + 18 + 8;
        } else {
            i = 8;
        }
        if (this.exceptionCount > 0) {
            this.cw.newUTF8("Exceptions");
            return i + (this.exceptionCount * 2) + 8;
        }
        return i;
    }

    @Override // com.alibaba.fastjson.asm.MethodVisitor
    public void visitInsn(int i) {
        this.code.putByte(i);
    }

    @Override // com.alibaba.fastjson.asm.MethodVisitor
    public void visitLabel(Label label) {
        ByteVector byteVector = this.code;
        label.resolve(this, byteVector.length, byteVector.data);
    }

    @Override // com.alibaba.fastjson.asm.MethodVisitor
    public void visitLdcInsn(Object obj) {
        Item itemNewConstItem = this.cw.newConstItem(obj);
        int i = itemNewConstItem.index;
        int i2 = itemNewConstItem.type;
        if (i2 != 5 && i2 != 6) {
            if (i >= 256) {
                this.code.put12(19, i);
                return;
            } else {
                this.code.put11(18, i);
                return;
            }
        }
        this.code.put12(20, i);
    }

    public final void put(ByteVector byteVector) {
        int i;
        byteVector.putShort(this.access & (-393217));
        byteVector.putShort(this.name);
        byteVector.putShort(this.desc);
        if (this.code.length > 0) {
            i = 1;
        } else {
            i = 0;
        }
        if (this.exceptionCount > 0) {
            i++;
        }
        byteVector.putShort(i);
        int i2 = this.code.length;
        if (i2 > 0) {
            byteVector.putShort(this.cw.newUTF8("Code"));
            byteVector.putInt(i2 + 12);
            byteVector.putShort(this.maxStack);
            byteVector.putShort(this.maxLocals);
            byteVector.putInt(this.code.length);
            ByteVector byteVector2 = this.code;
            byteVector.putByteArray(byteVector2.data, 0, byteVector2.length);
            byteVector.putShort(0);
            byteVector.putShort(0);
        }
        if (this.exceptionCount > 0) {
            byteVector.putShort(this.cw.newUTF8("Exceptions"));
            byteVector.putInt((this.exceptionCount * 2) + 2);
            byteVector.putShort(this.exceptionCount);
            for (int i3 = 0; i3 < this.exceptionCount; i3++) {
                byteVector.putShort(this.exceptions[i3]);
            }
        }
    }

    @Override // com.alibaba.fastjson.asm.MethodVisitor
    public void visitIntInsn(int i, int i2) {
        this.code.put11(i, i2);
    }

    @Override // com.alibaba.fastjson.asm.MethodVisitor
    public void visitMaxs(int i, int i2) {
        this.maxStack = i;
        this.maxLocals = i2;
    }

    @Override // com.alibaba.fastjson.asm.MethodVisitor
    public void visitIincInsn(int i, int i2) {
        ByteVector byteVector = this.code;
        byteVector.putByte(132);
        byteVector.put11(i, i2);
    }

    @Override // com.alibaba.fastjson.asm.MethodVisitor
    public void visitTypeInsn(int i, String str) {
        this.code.put12(i, this.cw.newClassItem(str).index);
    }

    @Override // com.alibaba.fastjson.asm.MethodVisitor
    public void visitJumpInsn(int i, Label label) {
        if ((label.status & 2) != 0 && label.position - this.code.length < -32768) {
            throw new UnsupportedOperationException();
        }
        this.code.putByte(i);
        label.put(this, this.code, r1.length - 1);
    }

    @Override // com.alibaba.fastjson.asm.MethodVisitor
    public void visitVarInsn(int i, int i2) {
        int i3;
        if (i2 < 4) {
            if (i != 169) {
                if (i < 54) {
                    i3 = ((i - 21) << 2) + 26;
                } else {
                    i3 = ((i - 54) << 2) + 59;
                }
                this.code.putByte(i3 + i2);
                return;
            }
        } else if (i2 >= 256) {
            ByteVector byteVector = this.code;
            byteVector.putByte(196);
            byteVector.put12(i, i2);
            return;
        }
        this.code.put11(i, i2);
    }

    @Override // com.alibaba.fastjson.asm.MethodVisitor
    public void visitFieldInsn(int i, String str, String str2, String str3) {
        this.code.put12(i, this.cw.newFieldItem(str, str2, str3).index);
    }

    @Override // com.alibaba.fastjson.asm.MethodVisitor
    public void visitMethodInsn(int i, String str, String str2, String str3) {
        boolean z;
        if (i == 185) {
            z = true;
        } else {
            z = false;
        }
        Item itemNewMethodItem = this.cw.newMethodItem(str, str2, str3, z);
        int argumentsAndReturnSizes = itemNewMethodItem.intVal;
        if (z) {
            if (argumentsAndReturnSizes == 0) {
                argumentsAndReturnSizes = Type.getArgumentsAndReturnSizes(str3);
                itemNewMethodItem.intVal = argumentsAndReturnSizes;
            }
            ByteVector byteVector = this.code;
            byteVector.put12(185, itemNewMethodItem.index);
            byteVector.put11(argumentsAndReturnSizes >> 2, 0);
            return;
        }
        this.code.put12(i, itemNewMethodItem.index);
    }

    public MethodWriter(ClassWriter classWriter, int i, String str, String str2, String str3, String[] strArr) {
        if (classWriter.firstMethod == null) {
            classWriter.firstMethod = this;
        } else {
            classWriter.lastMethod.next = this;
        }
        classWriter.lastMethod = this;
        this.cw = classWriter;
        this.access = i;
        this.name = classWriter.newUTF8(str);
        this.desc = classWriter.newUTF8(str2);
        if (strArr != null && strArr.length > 0) {
            int length = strArr.length;
            this.exceptionCount = length;
            this.exceptions = new int[length];
            for (int i2 = 0; i2 < this.exceptionCount; i2++) {
                this.exceptions[i2] = classWriter.newClassItem(strArr[i2]).index;
            }
        }
    }
}

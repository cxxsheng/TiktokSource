package com.alibaba.fastjson.asm;

/* loaded from: classes41.dex */
public class ClassReader {
    public final byte[] b;
    public final int header;
    public final int[] items;
    public final int maxStringLength;
    public boolean readAnnotations;
    public final String[] strings;

    private int getAttributes() {
        int i = this.header;
        int unsignedShort = i + 8 + (readUnsignedShort(i + 6) * 2);
        for (int unsignedShort2 = readUnsignedShort(unsignedShort); unsignedShort2 > 0; unsignedShort2--) {
            for (int unsignedShort3 = readUnsignedShort(unsignedShort + 8); unsignedShort3 > 0; unsignedShort3--) {
                unsignedShort += readInt(unsignedShort + 12) + 6;
            }
            unsignedShort += 8;
        }
        int i2 = unsignedShort + 2;
        for (int unsignedShort4 = readUnsignedShort(i2); unsignedShort4 > 0; unsignedShort4--) {
            for (int unsignedShort5 = readUnsignedShort(i2 + 8); unsignedShort5 > 0; unsignedShort5--) {
                i2 += readInt(i2 + 12) + 6;
            }
            i2 += 8;
        }
        return i2 + 2;
    }

    private int readUnsignedShort(int i) {
        byte[] bArr = this.b;
        return (bArr[i + 1] & 255) | ((bArr[i] & 255) << 8);
    }

    private int readInt(int i) {
        byte[] bArr = this.b;
        return (bArr[i + 3] & 255) | ((bArr[i] & 255) << 24) | ((bArr[i + 1] & 255) << 16) | ((bArr[i + 2] & 255) << 8);
    }

    public void accept(TypeCollector typeCollector) {
        int i;
        char[] cArr = new char[this.maxStringLength];
        if (this.readAnnotations) {
            int attributes = getAttributes();
            for (int unsignedShort = readUnsignedShort(attributes); unsignedShort > 0; unsignedShort--) {
                if ("RuntimeVisibleAnnotations".equals(readUTF8(attributes + 2, cArr))) {
                    i = attributes + 8;
                    break;
                }
                attributes += readInt(attributes + 4) + 6;
            }
            i = 0;
        } else {
            i = 0;
        }
        int i2 = this.header;
        readUnsignedShort(i2 + 4);
        int i3 = i2 + 8;
        for (int i4 = 0; i4 < readUnsignedShort(i2 + 6); i4++) {
            i3 += 2;
        }
        int i5 = i3 + 2;
        int i6 = i5;
        for (int unsignedShort2 = readUnsignedShort(i3); unsignedShort2 > 0; unsignedShort2--) {
            i6 += 8;
            for (int unsignedShort3 = readUnsignedShort(i6 + 6); unsignedShort3 > 0; unsignedShort3--) {
                i6 += readInt(i6 + 2) + 6;
            }
        }
        int i7 = i6 + 2;
        for (int unsignedShort4 = readUnsignedShort(i6); unsignedShort4 > 0; unsignedShort4--) {
            i7 += 8;
            for (int unsignedShort5 = readUnsignedShort(i7 + 6); unsignedShort5 > 0; unsignedShort5--) {
                i7 += readInt(i7 + 2) + 6;
            }
        }
        int i8 = i7 + 2;
        for (int unsignedShort6 = readUnsignedShort(i7); unsignedShort6 > 0; unsignedShort6--) {
            i8 += readInt(i8 + 2) + 6;
        }
        if (i != 0) {
            int i9 = i + 2;
            for (int unsignedShort7 = readUnsignedShort(i); unsignedShort7 > 0; unsignedShort7--) {
                typeCollector.visitAnnotation(readUTF8(i9, cArr));
            }
        }
        for (int unsignedShort8 = readUnsignedShort(i3); unsignedShort8 > 0; unsignedShort8--) {
            i5 += 8;
            for (int unsignedShort9 = readUnsignedShort(i5 + 6); unsignedShort9 > 0; unsignedShort9--) {
                i5 += readInt(i5 + 2) + 6;
            }
        }
        int method = i5 + 2;
        for (int unsignedShort10 = readUnsignedShort(i5); unsignedShort10 > 0; unsignedShort10--) {
            method = readMethod(typeCollector, cArr, method);
        }
    }

    private String readUTF8(int i, char[] cArr) {
        int unsignedShort = readUnsignedShort(i);
        String[] strArr = this.strings;
        String str = strArr[unsignedShort];
        if (str != null) {
            return str;
        }
        int i2 = this.items[unsignedShort];
        String utf = readUTF(i2 + 2, readUnsignedShort(i2), cArr);
        strArr[unsignedShort] = utf;
        return utf;
    }

    /* JADX WARN: Removed duplicated region for block: B:21:0x0060  */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct add '--show-bad-code' argument
    */
    public ClassReader(java.io.InputStream r11, boolean r12) throws java.io.IOException {
        /*
            r10 = this;
            r10.<init>()
            r10.readAnnotations = r12
            java.io.ByteArrayOutputStream r3 = new java.io.ByteArrayOutputStream
            r3.<init>()
            r0 = 1024(0x400, float:1.435E-42)
            byte[] r2 = new byte[r0]
        Le:
            int r1 = r11.read(r2)
            r0 = -1
            r8 = 0
            if (r1 != r0) goto L6d
            r11.close()
            byte[] r0 = r3.toByteArray()
            r10.b = r0
            r0 = 8
            int r0 = r10.readUnsignedShort(r0)
            int[] r0 = new int[r0]
            r10.items = r0
            int r9 = r0.length
            java.lang.String[] r0 = new java.lang.String[r9]
            r10.strings = r0
            r7 = 1
            r6 = 10
            r5 = 1
        L32:
            if (r5 >= r9) goto L73
            int[] r0 = r10.items
            int r1 = r6 + 1
            r0[r5] = r1
            byte[] r0 = r10.b
            r4 = r0[r6]
            r3 = 3
            if (r4 == r7) goto L64
            r0 = 15
            r2 = 4
            if (r4 == r0) goto L62
            r1 = 18
            r0 = 5
            if (r4 == r1) goto L60
            if (r4 == r3) goto L60
            if (r4 == r2) goto L60
            if (r4 == r0) goto L5b
            r0 = 6
            if (r4 == r0) goto L5b
            switch(r4) {
                case 9: goto L60;
                case 10: goto L60;
                case 11: goto L60;
                case 12: goto L60;
                default: goto L57;
            }
        L57:
            int r6 = r6 + r3
            int r5 = r5 + 1
            goto L32
        L5b:
            int r5 = r5 + 1
            r3 = 9
            goto L57
        L60:
            r3 = 5
            goto L57
        L62:
            r3 = 4
            goto L57
        L64:
            int r0 = r10.readUnsignedShort(r1)
            int r3 = r3 + r0
            if (r3 <= r8) goto L57
            r8 = r3
            goto L57
        L6d:
            if (r1 <= 0) goto Le
            r3.write(r2, r8, r1)
            goto Le
        L73:
            r10.maxStringLength = r8
            r10.header = r6
            return
        */
        throw new UnsupportedOperationException("Method not decompiled: com.alibaba.fastjson.asm.ClassReader.<init>(java.io.InputStream, boolean):void");
    }

    private String readUTF(int i, int i2, char[] cArr) {
        int i3;
        int i4 = i2 + i;
        byte[] bArr = this.b;
        int i5 = 0;
        char c = 0;
        char c2 = 0;
        while (i < i4) {
            int i6 = i + 1;
            byte b = bArr[i];
            if (c != 0) {
                if (c != 1) {
                    i3 = (b & 63) | (c2 << 6);
                    c2 = (char) i3;
                    c = 1;
                } else {
                    cArr[i5] = (char) ((b & 63) | (c2 << 6));
                    i5++;
                    c = 0;
                }
            } else {
                int i7 = b & 255;
                if (i7 < 128) {
                    cArr[i5] = (char) i7;
                    i5++;
                } else if (i7 < 224 && i7 > 191) {
                    i3 = i7 & 31;
                    c2 = (char) i3;
                    c = 1;
                } else {
                    c2 = (char) (i7 & 15);
                    c = 2;
                }
            }
            i = i6;
        }
        return new String(cArr, 0, i5);
    }

    private int readMethod(TypeCollector typeCollector, char[] cArr, int i) {
        int unsignedShort = readUnsignedShort(i);
        String utf8 = readUTF8(i + 2, cArr);
        String utf82 = readUTF8(i + 4, cArr);
        int i2 = i + 8;
        int i3 = 0;
        int i4 = 0;
        for (int unsignedShort2 = readUnsignedShort(i + 6); unsignedShort2 > 0; unsignedShort2--) {
            String utf83 = readUTF8(i2, cArr);
            int i5 = readInt(i2 + 2);
            int i6 = i2 + 6;
            if (utf83.equals("Code")) {
                i4 = i6;
            }
            i2 = i6 + i5;
        }
        MethodCollector methodCollectorVisitMethod = typeCollector.visitMethod(unsignedShort, utf8, utf82);
        if (methodCollectorVisitMethod != null && i4 != 0) {
            int i7 = i4 + 8 + readInt(i4 + 4);
            int i8 = i7 + 2;
            for (int unsignedShort3 = readUnsignedShort(i7); unsignedShort3 > 0; unsignedShort3--) {
                i8 += 8;
            }
            int i9 = i8 + 2;
            int i10 = 0;
            for (int unsignedShort4 = readUnsignedShort(i8); unsignedShort4 > 0; unsignedShort4--) {
                String utf84 = readUTF8(i9, cArr);
                if (utf84.equals("LocalVariableTable")) {
                    i3 = i9 + 6;
                } else if (utf84.equals("LocalVariableTypeTable")) {
                    i10 = i9 + 6;
                }
                i9 += readInt(i9 + 2) + 6;
            }
            if (i3 != 0) {
                if (i10 != 0) {
                    int unsignedShort5 = readUnsignedShort(i10) * 3;
                    int i11 = i10 + 2;
                    while (unsignedShort5 > 0) {
                        readUnsignedShort(i11 + 8);
                        unsignedShort5 = ((unsignedShort5 - 1) - 1) - 1;
                        readUnsignedShort(i11);
                        i11 += 10;
                    }
                }
                int i12 = i3 + 2;
                for (int unsignedShort6 = readUnsignedShort(i3); unsignedShort6 > 0; unsignedShort6--) {
                    methodCollectorVisitMethod.visitLocalVariable(readUTF8(i12 + 4, cArr), readUnsignedShort(i12 + 8));
                    i12 += 10;
                }
            }
        }
        return i2;
    }
}

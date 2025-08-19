package com.android.dx.io.instructions;

import X.C1I8L;
import X.C1I8M;
import X.C1I8N;
import X.C1I8O;
import X.C1I8P;
import X.C1I8Q;
import X.C2374461HqT;
import X.C2374501HqX;
import X.C2376911HuQ;
import X.C2376921HuR;
import X.C2376961HuV;
import X.C2376971HuW;
import X.C2376981HuX;
import com.android.dex.DexException;
import com.bytedance.memoryx.StringBuilderCache;
import java.util.Arrays;

/* loaded from: classes49.dex */
public enum InstructionCodec {
    FORMAT_00X { // from class: com.android.dx.io.instructions.InstructionCodec.1
        @Override // com.android.dx.io.instructions.InstructionCodec
        public void encode(C1I8N c1i8n, C1I8L c1i8l) {
            c1i8l.write();
        }

        @Override // com.android.dx.io.instructions.InstructionCodec
        public C1I8N decode(int i, C1I8M c1i8m) {
            return new C1I8Q(this, i, 0, 0, 0L);
        }
    },
    FORMAT_10X { // from class: com.android.dx.io.instructions.InstructionCodec.2
        @Override // com.android.dx.io.instructions.InstructionCodec
        public void encode(C1I8N c1i8n, C1I8L c1i8l) {
            c1i8l.write();
        }

        @Override // com.android.dx.io.instructions.InstructionCodec
        public C1I8N decode(int i, C1I8M c1i8m) {
            return new C1I8Q(this, InstructionCodec.byte0(i), 0, 0, InstructionCodec.byte1(i));
        }
    },
    FORMAT_12X { // from class: com.android.dx.io.instructions.InstructionCodec.3
        @Override // com.android.dx.io.instructions.InstructionCodec
        public C1I8N decode(int i, C1I8M c1i8m) {
            return new C1I8P(this, InstructionCodec.byte0(i), 0, 0, 0L, InstructionCodec.nibble2(i), InstructionCodec.nibble3(i));
        }

        @Override // com.android.dx.io.instructions.InstructionCodec
        public void encode(C1I8N c1i8n, C1I8L c1i8l) {
            InstructionCodec.codeUnit((short) c1i8n.LIZ, InstructionCodec.makeByte(c1i8n.LIZ(), c1i8n.LIZJ()));
            c1i8l.write();
        }
    },
    FORMAT_11N { // from class: com.android.dx.io.instructions.InstructionCodec.4
        @Override // com.android.dx.io.instructions.InstructionCodec
        public C1I8N decode(int i, C1I8M c1i8m) {
            return new C1I8O(this, InstructionCodec.byte0(i), 0, 0, (InstructionCodec.nibble3(i) << 28) >> 28, InstructionCodec.nibble2(i));
        }

        @Override // com.android.dx.io.instructions.InstructionCodec
        public void encode(C1I8N c1i8n, C1I8L c1i8l) {
            short s = (short) c1i8n.LIZ;
            int iLIZ = c1i8n.LIZ();
            long j = c1i8n.LIZLLL;
            if (j >= -8 && j <= 7) {
                InstructionCodec.codeUnit(s, InstructionCodec.makeByte(iLIZ, ((int) j) & 15));
                c1i8l.write();
            } else {
                StringBuilder sb = StringBuilderCache.get();
                sb.append("Literal out of range: ");
                sb.append(C2374501HqX.LJFF(c1i8n.LIZLLL));
                throw new DexException(StringBuilderCache.release(sb));
            }
        }
    },
    FORMAT_11X { // from class: com.android.dx.io.instructions.InstructionCodec.5
        @Override // com.android.dx.io.instructions.InstructionCodec
        public void encode(C1I8N c1i8n, C1I8L c1i8l) {
            InstructionCodec.codeUnit(c1i8n.LIZ, c1i8n.LIZ());
            c1i8l.write();
        }

        @Override // com.android.dx.io.instructions.InstructionCodec
        public C1I8N decode(int i, C1I8M c1i8m) {
            return new C1I8O(this, InstructionCodec.byte0(i), 0, 0, 0L, InstructionCodec.byte1(i));
        }
    },
    FORMAT_10T { // from class: com.android.dx.io.instructions.InstructionCodec.6
        @Override // com.android.dx.io.instructions.InstructionCodec
        public C1I8N decode(int i, C1I8M c1i8m) {
            return new C1I8Q(this, InstructionCodec.byte0(i), 0, (c1i8m.hi() - 1) + ((byte) InstructionCodec.byte1(i)), 0L);
        }

        @Override // com.android.dx.io.instructions.InstructionCodec
        public void encode(C1I8N c1i8n, C1I8L c1i8l) {
            int iHi = c1i8n.LIZJ - c1i8l.hi();
            if (iHi == ((byte) iHi)) {
                InstructionCodec.codeUnit(c1i8n.LIZ, iHi & 255);
                c1i8l.write();
            } else {
                StringBuilder sb = StringBuilderCache.get();
                sb.append("Target out of range: ");
                sb.append(C2374501HqX.LIZ(iHi));
                throw new DexException(StringBuilderCache.release(sb));
            }
        }
    },
    FORMAT_20T { // from class: com.android.dx.io.instructions.InstructionCodec.7
        @Override // com.android.dx.io.instructions.InstructionCodec
        public void encode(C1I8N c1i8n, C1I8L c1i8l) {
            c1i8n.LJIIJJI(c1i8l.hi());
            c1i8l.LJIIJ();
        }

        @Override // com.android.dx.io.instructions.InstructionCodec
        public C1I8N decode(int i, C1I8M c1i8m) {
            return new C1I8Q(this, InstructionCodec.byte0(i), 0, (c1i8m.hi() - 1) + ((short) c1i8m.read()), InstructionCodec.byte1(i));
        }
    },
    FORMAT_20BC { // from class: com.android.dx.io.instructions.InstructionCodec.8
        @Override // com.android.dx.io.instructions.InstructionCodec
        public void encode(C1I8N c1i8n, C1I8L c1i8l) {
            InstructionCodec.codeUnit(c1i8n.LIZ, c1i8n.LJII());
            c1i8l.LJIIJ();
        }

        @Override // com.android.dx.io.instructions.InstructionCodec
        public C1I8N decode(int i, C1I8M c1i8m) {
            return new C1I8Q(this, InstructionCodec.byte0(i), c1i8m.read(), 0, InstructionCodec.byte1(i));
        }
    },
    FORMAT_22X { // from class: com.android.dx.io.instructions.InstructionCodec.9
        @Override // com.android.dx.io.instructions.InstructionCodec
        public void encode(C1I8N c1i8n, C1I8L c1i8l) {
            InstructionCodec.codeUnit(c1i8n.LIZ, c1i8n.LIZ());
            c1i8n.LIZLLL();
            c1i8l.LJIIJ();
        }

        @Override // com.android.dx.io.instructions.InstructionCodec
        public C1I8N decode(int i, C1I8M c1i8m) {
            return new C1I8P(this, InstructionCodec.byte0(i), 0, 0, 0L, InstructionCodec.byte1(i), c1i8m.read());
        }
    },
    FORMAT_21T { // from class: com.android.dx.io.instructions.InstructionCodec.10
        @Override // com.android.dx.io.instructions.InstructionCodec
        public C1I8N decode(int i, C1I8M c1i8m) {
            return new C1I8O(this, InstructionCodec.byte0(i), 0, (c1i8m.hi() - 1) + ((short) c1i8m.read()), 0L, InstructionCodec.byte1(i));
        }

        @Override // com.android.dx.io.instructions.InstructionCodec
        public void encode(C1I8N c1i8n, C1I8L c1i8l) {
            c1i8n.LJIIJJI(c1i8l.hi());
            InstructionCodec.codeUnit(c1i8n.LIZ, c1i8n.LIZ());
            c1i8l.LJIIJ();
        }
    },
    FORMAT_21S { // from class: com.android.dx.io.instructions.InstructionCodec.11
        @Override // com.android.dx.io.instructions.InstructionCodec
        public void encode(C1I8N c1i8n, C1I8L c1i8l) {
            InstructionCodec.codeUnit(c1i8n.LIZ, c1i8n.LIZ());
            c1i8n.LJIIIIZZ();
            c1i8l.LJIIJ();
        }

        @Override // com.android.dx.io.instructions.InstructionCodec
        public C1I8N decode(int i, C1I8M c1i8m) {
            return new C1I8O(this, InstructionCodec.byte0(i), 0, 0, (short) c1i8m.read(), InstructionCodec.byte1(i));
        }
    },
    FORMAT_21H { // from class: com.android.dx.io.instructions.InstructionCodec.12
        @Override // com.android.dx.io.instructions.InstructionCodec
        public void encode(C1I8N c1i8n, C1I8L c1i8l) {
            InstructionCodec.codeUnit(c1i8n.LIZ, c1i8n.LIZ());
            c1i8l.LJIIJ();
        }

        @Override // com.android.dx.io.instructions.InstructionCodec
        public C1I8N decode(int i, C1I8M c1i8m) {
            char c;
            int iByte0 = InstructionCodec.byte0(i);
            int iByte1 = InstructionCodec.byte1(i);
            long j = (short) c1i8m.read();
            if (iByte0 == 21) {
                c = 16;
            } else {
                c = '0';
            }
            return new C1I8O(this, iByte0, 0, 0, j << c, iByte1);
        }
    },
    FORMAT_21C { // from class: com.android.dx.io.instructions.InstructionCodec.13
        @Override // com.android.dx.io.instructions.InstructionCodec
        public void encode(C1I8N c1i8n, C1I8L c1i8l) {
            InstructionCodec.codeUnit(c1i8n.LIZ, c1i8n.LIZ());
            c1i8l.LJIIJ();
        }

        @Override // com.android.dx.io.instructions.InstructionCodec
        public C1I8N decode(int i, C1I8M c1i8m) {
            int iByte0 = InstructionCodec.byte0(i);
            int iByte1 = InstructionCodec.byte1(i);
            int i2 = c1i8m.read();
            C2374461HqT.LIZIZ(iByte0);
            return new C1I8O(this, iByte0, i2, 0, 0L, iByte1);
        }
    },
    FORMAT_23X { // from class: com.android.dx.io.instructions.InstructionCodec.14
        @Override // com.android.dx.io.instructions.InstructionCodec
        public C1I8N decode(int i, C1I8M c1i8m) {
            int iByte0 = InstructionCodec.byte0(i);
            int iByte1 = InstructionCodec.byte1(i);
            int i2 = c1i8m.read();
            return new C2376971HuW(this, iByte0, 0, iByte1, InstructionCodec.byte0(i2), InstructionCodec.byte1(i2));
        }

        @Override // com.android.dx.io.instructions.InstructionCodec
        public void encode(C1I8N c1i8n, C1I8L c1i8l) {
            InstructionCodec.codeUnit(c1i8n.LIZ, c1i8n.LIZ());
            InstructionCodec.codeUnit(c1i8n.LIZJ(), c1i8n.LJ());
            c1i8l.LJIIJ();
        }
    },
    FORMAT_22B { // from class: com.android.dx.io.instructions.InstructionCodec.15
        @Override // com.android.dx.io.instructions.InstructionCodec
        public C1I8N decode(int i, C1I8M c1i8m) {
            return new C1I8P(this, InstructionCodec.byte0(i), 0, 0, (byte) InstructionCodec.byte1(r0), InstructionCodec.byte1(i), InstructionCodec.byte0(c1i8m.read()));
        }

        @Override // com.android.dx.io.instructions.InstructionCodec
        public void encode(C1I8N c1i8n, C1I8L c1i8l) {
            InstructionCodec.codeUnit(c1i8n.LIZ, c1i8n.LIZ());
            InstructionCodec.codeUnit(c1i8n.LIZJ(), c1i8n.LJII());
            c1i8l.LJIIJ();
        }
    },
    FORMAT_22T { // from class: com.android.dx.io.instructions.InstructionCodec.16
        @Override // com.android.dx.io.instructions.InstructionCodec
        public void encode(C1I8N c1i8n, C1I8L c1i8l) {
            c1i8n.LJIIJJI(c1i8l.hi());
            InstructionCodec.codeUnit(c1i8n.LIZ, InstructionCodec.makeByte(c1i8n.LIZ(), c1i8n.LIZJ()));
            c1i8l.LJIIJ();
        }

        @Override // com.android.dx.io.instructions.InstructionCodec
        public C1I8N decode(int i, C1I8M c1i8m) {
            return new C1I8P(this, InstructionCodec.byte0(i), 0, (c1i8m.hi() - 1) + ((short) c1i8m.read()), 0L, InstructionCodec.nibble2(i), InstructionCodec.nibble3(i));
        }
    },
    FORMAT_22S { // from class: com.android.dx.io.instructions.InstructionCodec.17
        @Override // com.android.dx.io.instructions.InstructionCodec
        public C1I8N decode(int i, C1I8M c1i8m) {
            return new C1I8P(this, InstructionCodec.byte0(i), 0, 0, (short) c1i8m.read(), InstructionCodec.nibble2(i), InstructionCodec.nibble3(i));
        }

        @Override // com.android.dx.io.instructions.InstructionCodec
        public void encode(C1I8N c1i8n, C1I8L c1i8l) {
            InstructionCodec.codeUnit(c1i8n.LIZ, InstructionCodec.makeByte(c1i8n.LIZ(), c1i8n.LIZJ()));
            c1i8n.LJIIIIZZ();
            c1i8l.LJIIJ();
        }
    },
    FORMAT_22C { // from class: com.android.dx.io.instructions.InstructionCodec.18
        @Override // com.android.dx.io.instructions.InstructionCodec
        public C1I8N decode(int i, C1I8M c1i8m) {
            int iByte0 = InstructionCodec.byte0(i);
            int iNibble2 = InstructionCodec.nibble2(i);
            int iNibble3 = InstructionCodec.nibble3(i);
            int i2 = c1i8m.read();
            C2374461HqT.LIZIZ(iByte0);
            return new C1I8P(this, iByte0, i2, 0, 0L, iNibble2, iNibble3);
        }

        @Override // com.android.dx.io.instructions.InstructionCodec
        public void encode(C1I8N c1i8n, C1I8L c1i8l) {
            InstructionCodec.codeUnit(c1i8n.LIZ, InstructionCodec.makeByte(c1i8n.LIZ(), c1i8n.LIZJ()));
            c1i8l.LJIIJ();
        }
    },
    FORMAT_22CS { // from class: com.android.dx.io.instructions.InstructionCodec.19
        @Override // com.android.dx.io.instructions.InstructionCodec
        public C1I8N decode(int i, C1I8M c1i8m) {
            return new C1I8P(this, InstructionCodec.byte0(i), c1i8m.read(), 0, 0L, InstructionCodec.nibble2(i), InstructionCodec.nibble3(i));
        }

        @Override // com.android.dx.io.instructions.InstructionCodec
        public void encode(C1I8N c1i8n, C1I8L c1i8l) {
            InstructionCodec.codeUnit(c1i8n.LIZ, InstructionCodec.makeByte(c1i8n.LIZ(), c1i8n.LIZJ()));
            c1i8l.LJIIJ();
        }
    },
    FORMAT_30T { // from class: com.android.dx.io.instructions.InstructionCodec.20
        @Override // com.android.dx.io.instructions.InstructionCodec
        public C1I8N decode(int i, C1I8M c1i8m) {
            return new C1I8Q(this, InstructionCodec.byte0(i), 0, (c1i8m.hi() - 1) + c1i8m.readInt(), InstructionCodec.byte1(i));
        }

        @Override // com.android.dx.io.instructions.InstructionCodec
        public void encode(C1I8N c1i8n, C1I8L c1i8l) {
            int iHi = c1i8n.LIZJ - c1i8l.hi();
            InstructionCodec.unit0(iHi);
            InstructionCodec.unit1(iHi);
            c1i8l.LIZLLL();
        }
    },
    FORMAT_32X { // from class: com.android.dx.io.instructions.InstructionCodec.21
        @Override // com.android.dx.io.instructions.InstructionCodec
        public void encode(C1I8N c1i8n, C1I8L c1i8l) {
            c1i8n.LIZIZ();
            c1i8n.LIZLLL();
            c1i8l.LIZLLL();
        }

        @Override // com.android.dx.io.instructions.InstructionCodec
        public C1I8N decode(int i, C1I8M c1i8m) {
            return new C1I8P(this, InstructionCodec.byte0(i), 0, 0, InstructionCodec.byte1(i), c1i8m.read(), c1i8m.read());
        }
    },
    FORMAT_31I { // from class: com.android.dx.io.instructions.InstructionCodec.22
        @Override // com.android.dx.io.instructions.InstructionCodec
        public C1I8N decode(int i, C1I8M c1i8m) {
            return new C1I8O(this, InstructionCodec.byte0(i), 0, 0, c1i8m.readInt(), InstructionCodec.byte1(i));
        }

        @Override // com.android.dx.io.instructions.InstructionCodec
        public void encode(C1I8N c1i8n, C1I8L c1i8l) {
            long j = c1i8n.LIZLLL;
            int i = (int) j;
            if (j == i) {
                InstructionCodec.codeUnit(c1i8n.LIZ, c1i8n.LIZ());
                InstructionCodec.unit0(i);
                InstructionCodec.unit1(i);
                c1i8l.LIZLLL();
                return;
            }
            StringBuilder sb = StringBuilderCache.get();
            sb.append("Literal out of range: ");
            sb.append(C2374501HqX.LJFF(c1i8n.LIZLLL));
            throw new DexException(StringBuilderCache.release(sb));
        }
    },
    FORMAT_31T { // from class: com.android.dx.io.instructions.InstructionCodec.23
        @Override // com.android.dx.io.instructions.InstructionCodec
        public void encode(C1I8N c1i8n, C1I8L c1i8l) {
            int iHi = c1i8n.LIZJ - c1i8l.hi();
            InstructionCodec.codeUnit(c1i8n.LIZ, c1i8n.LIZ());
            InstructionCodec.unit0(iHi);
            InstructionCodec.unit1(iHi);
            c1i8l.LIZLLL();
        }

        @Override // com.android.dx.io.instructions.InstructionCodec
        public C1I8N decode(int i, C1I8M c1i8m) {
            int iHi = c1i8m.hi() - 1;
            int iByte0 = InstructionCodec.byte0(i);
            int iByte1 = InstructionCodec.byte1(i);
            int i2 = iHi + c1i8m.readInt();
            if (iByte0 == 43 || iByte0 == 44) {
                c1i8m.LIZ();
            }
            return new C1I8O(this, iByte0, 0, i2, 0L, iByte1);
        }
    },
    FORMAT_31C { // from class: com.android.dx.io.instructions.InstructionCodec.24
        @Override // com.android.dx.io.instructions.InstructionCodec
        public C1I8N decode(int i, C1I8M c1i8m) {
            int iByte0 = InstructionCodec.byte0(i);
            int iByte1 = InstructionCodec.byte1(i);
            int i2 = c1i8m.readInt();
            C2374461HqT.LIZIZ(iByte0);
            return new C1I8O(this, iByte0, i2, 0, 0L, iByte1);
        }

        @Override // com.android.dx.io.instructions.InstructionCodec
        public void encode(C1I8N c1i8n, C1I8L c1i8l) {
            int i = c1i8n.LIZIZ;
            InstructionCodec.codeUnit(c1i8n.LIZ, c1i8n.LIZ());
            InstructionCodec.unit0(i);
            InstructionCodec.unit1(i);
            c1i8l.LIZLLL();
        }
    },
    FORMAT_35C { // from class: com.android.dx.io.instructions.InstructionCodec.25
        @Override // com.android.dx.io.instructions.InstructionCodec
        public void encode(C1I8N c1i8n, C1I8L c1i8l) {
            InstructionCodec.encodeRegisterList(c1i8n, c1i8l);
        }

        @Override // com.android.dx.io.instructions.InstructionCodec
        public C1I8N decode(int i, C1I8M c1i8m) {
            return InstructionCodec.decodeRegisterList(this, i, c1i8m);
        }
    },
    FORMAT_35MS { // from class: com.android.dx.io.instructions.InstructionCodec.26
        @Override // com.android.dx.io.instructions.InstructionCodec
        public void encode(C1I8N c1i8n, C1I8L c1i8l) {
            InstructionCodec.encodeRegisterList(c1i8n, c1i8l);
        }

        @Override // com.android.dx.io.instructions.InstructionCodec
        public C1I8N decode(int i, C1I8M c1i8m) {
            return InstructionCodec.decodeRegisterList(this, i, c1i8m);
        }
    },
    FORMAT_35MI { // from class: com.android.dx.io.instructions.InstructionCodec.27
        @Override // com.android.dx.io.instructions.InstructionCodec
        public void encode(C1I8N c1i8n, C1I8L c1i8l) {
            InstructionCodec.encodeRegisterList(c1i8n, c1i8l);
        }

        @Override // com.android.dx.io.instructions.InstructionCodec
        public C1I8N decode(int i, C1I8M c1i8m) {
            return InstructionCodec.decodeRegisterList(this, i, c1i8m);
        }
    },
    FORMAT_3RC { // from class: com.android.dx.io.instructions.InstructionCodec.28
        @Override // com.android.dx.io.instructions.InstructionCodec
        public void encode(C1I8N c1i8n, C1I8L c1i8l) {
            InstructionCodec.encodeRegisterRange(c1i8n, c1i8l);
        }

        @Override // com.android.dx.io.instructions.InstructionCodec
        public C1I8N decode(int i, C1I8M c1i8m) {
            return InstructionCodec.decodeRegisterRange(this, i, c1i8m);
        }
    },
    FORMAT_3RMS { // from class: com.android.dx.io.instructions.InstructionCodec.29
        @Override // com.android.dx.io.instructions.InstructionCodec
        public void encode(C1I8N c1i8n, C1I8L c1i8l) {
            InstructionCodec.encodeRegisterRange(c1i8n, c1i8l);
        }

        @Override // com.android.dx.io.instructions.InstructionCodec
        public C1I8N decode(int i, C1I8M c1i8m) {
            return InstructionCodec.decodeRegisterRange(this, i, c1i8m);
        }
    },
    FORMAT_3RMI { // from class: com.android.dx.io.instructions.InstructionCodec.30
        @Override // com.android.dx.io.instructions.InstructionCodec
        public void encode(C1I8N c1i8n, C1I8L c1i8l) {
            InstructionCodec.encodeRegisterRange(c1i8n, c1i8l);
        }

        @Override // com.android.dx.io.instructions.InstructionCodec
        public C1I8N decode(int i, C1I8M c1i8m) {
            return InstructionCodec.decodeRegisterRange(this, i, c1i8m);
        }
    },
    FORMAT_51L { // from class: com.android.dx.io.instructions.InstructionCodec.31
        @Override // com.android.dx.io.instructions.InstructionCodec
        public C1I8N decode(int i, C1I8M c1i8m) {
            return new C1I8O(this, InstructionCodec.byte0(i), 0, 0, c1i8m.readLong(), InstructionCodec.byte1(i));
        }

        @Override // com.android.dx.io.instructions.InstructionCodec
        public void encode(C1I8N c1i8n, C1I8L c1i8l) {
            long j = c1i8n.LIZLLL;
            InstructionCodec.codeUnit(c1i8n.LIZ, c1i8n.LIZ());
            InstructionCodec.unit0(j);
            InstructionCodec.unit1(j);
            InstructionCodec.unit2(j);
            InstructionCodec.unit3(j);
            c1i8l.LJFF();
        }
    },
    FORMAT_45CC { // from class: com.android.dx.io.instructions.InstructionCodec.32
        @Override // com.android.dx.io.instructions.InstructionCodec
        public void encode(C1I8N c1i8n, C1I8L c1i8l) {
            int i;
            C2376911HuQ c2376911HuQ = (C2376911HuQ) c1i8n;
            int i2 = c2376911HuQ.LIZ;
            int[] iArr = c2376911HuQ.LJFF;
            int i3 = 0;
            if (iArr.length > 4) {
                i = iArr[4];
            } else {
                i = 0;
            }
            InstructionCodec.codeUnit(i2, InstructionCodec.makeByte(i, iArr.length));
            int iLJ = c2376911HuQ.LJ();
            int iLJFF = c2376911HuQ.LJFF();
            int iLJI = c2376911HuQ.LJI();
            int[] iArr2 = c2376911HuQ.LJFF;
            if (iArr2.length > 3) {
                i3 = iArr2[3];
            }
            InstructionCodec.codeUnit(iLJ, iLJFF, iLJI, i3);
            c1i8l.LJ();
        }

        @Override // com.android.dx.io.instructions.InstructionCodec
        public C1I8N decode(int i, C1I8M c1i8m) {
            int iByte0 = InstructionCodec.byte0(i);
            if (iByte0 == 250) {
                int iNibble2 = InstructionCodec.nibble2(i);
                int iNibble3 = InstructionCodec.nibble3(i);
                int i2 = c1i8m.read();
                int i3 = c1i8m.read();
                int iNibble0 = InstructionCodec.nibble0(i3);
                int iNibble1 = InstructionCodec.nibble1(i3);
                int iNibble22 = InstructionCodec.nibble2(i3);
                int iNibble32 = InstructionCodec.nibble3(i3);
                int i4 = c1i8m.read();
                C2374461HqT.LIZIZ(iByte0);
                if (iNibble3 >= 1 && iNibble3 <= 5) {
                    return new C2376911HuQ(this, iByte0, i2, i4, Arrays.copyOfRange(new int[]{iNibble0, iNibble1, iNibble22, iNibble32, iNibble2}, 0, iNibble3));
                }
                StringBuilder sb = StringBuilderCache.get();
                sb.append("bogus registerCount: ");
                sb.append(C2374501HqX.LJI(iNibble3));
                throw new DexException(StringBuilderCache.release(sb));
            }
            throw new UnsupportedOperationException(String.valueOf(iByte0));
        }
    },
    FORMAT_4RCC { // from class: com.android.dx.io.instructions.InstructionCodec.33
        @Override // com.android.dx.io.instructions.InstructionCodec
        public C1I8N decode(int i, C1I8M c1i8m) {
            final int iByte0 = InstructionCodec.byte0(i);
            if (iByte0 == 251) {
                final int iByte1 = InstructionCodec.byte1(i);
                final int i2 = c1i8m.read();
                final int i3 = c1i8m.read();
                final int i4 = c1i8m.read();
                C2374461HqT.LIZIZ(iByte0);
                return new C1I8N(this, iByte0, i2, i3, iByte1, i4) { // from class: X.1HuP
                    public final int LJ;
                    public final int LJFF;
                    public final int LJI;

                    @Override // X.C1I8N
                    public final short LJIIIZ() {
                        return (short) this.LJI;
                    }

                    @Override // X.C1I8N
                    public final int LJ() {
                        return this.LJ;
                    }

                    @Override // X.C1I8N
                    public final int LJIIJ() {
                        return this.LJFF;
                    }

                    {
                        if (i4 == ((short) i4)) {
                            this.LJ = i3;
                            this.LJFF = iByte1;
                            this.LJI = i4;
                        } else {
                            StringBuilder sb = StringBuilderCache.get();
                            sb.append("protoIndex doesn't fit in a short: ");
                            sb.append(i4);
                            throw new IllegalArgumentException(StringBuilderCache.release(sb));
                        }
                    }
                };
            }
            throw new UnsupportedOperationException(String.valueOf(iByte0));
        }

        @Override // com.android.dx.io.instructions.InstructionCodec
        public void encode(C1I8N c1i8n, C1I8L c1i8l) {
            InstructionCodec.codeUnit(c1i8n.LIZ, c1i8n.LJIIJ());
            int iLJ = c1i8n.LJ();
            if (((-65536) & iLJ) == 0) {
                c1i8n.LJIIIZ();
                c1i8l.LJ();
            } else {
                StringBuilder sb = StringBuilderCache.get();
                sb.append("Register C out of range: ");
                sb.append(C2374501HqX.LJFF(iLJ));
                throw new DexException(StringBuilderCache.release(sb));
            }
        }
    },
    FORMAT_PACKED_SWITCH_PAYLOAD { // from class: com.android.dx.io.instructions.InstructionCodec.34
        @Override // com.android.dx.io.instructions.InstructionCodec
        public void encode(C1I8N c1i8n, C1I8L c1i8l) {
            int[] iArr = ((C2376961HuV) c1i8n).LJ;
            c1i8l.LIZJ();
            c1i8l.write();
            InstructionCodec.asUnsignedUnit(iArr.length);
            c1i8l.write();
            c1i8l.LIZIZ();
            int length = iArr.length;
            for (int i = 0; i < length; i++) {
                c1i8l.LIZIZ();
            }
        }

        @Override // com.android.dx.io.instructions.InstructionCodec
        public C1I8N decode(int i, C1I8M c1i8m) {
            int iLIZJ = c1i8m.LIZJ() - 1;
            int i2 = c1i8m.read();
            int i3 = c1i8m.readInt();
            int[] iArr = new int[i2];
            for (int i4 = 0; i4 < i2; i4++) {
                iArr[i4] = c1i8m.readInt() + iLIZJ;
            }
            return new C2376961HuV(this, i, i3, iArr);
        }
    },
    FORMAT_SPARSE_SWITCH_PAYLOAD { // from class: com.android.dx.io.instructions.InstructionCodec.35
        @Override // com.android.dx.io.instructions.InstructionCodec
        public C1I8N decode(int i, C1I8M c1i8m) {
            int iLIZJ = c1i8m.LIZJ() - 1;
            int i2 = c1i8m.read();
            int[] iArr = new int[i2];
            int[] iArr2 = new int[i2];
            for (int i3 = 0; i3 < i2; i3++) {
                iArr[i3] = c1i8m.readInt();
            }
            for (int i4 = 0; i4 < i2; i4++) {
                iArr2[i4] = c1i8m.readInt() + iLIZJ;
            }
            return new C2376921HuR(this, i, iArr, iArr2);
        }

        @Override // com.android.dx.io.instructions.InstructionCodec
        public void encode(C1I8N c1i8n, C1I8L c1i8l) {
            C2376921HuR c2376921HuR = (C2376921HuR) c1i8n;
            int[] iArr = c2376921HuR.LJ;
            int[] iArr2 = c2376921HuR.LJFF;
            c1i8l.LIZJ();
            c1i8l.write();
            InstructionCodec.asUnsignedUnit(iArr2.length);
            c1i8l.write();
            int length = iArr.length;
            for (int i = 0; i < length; i++) {
                c1i8l.LIZIZ();
            }
            int length2 = iArr2.length;
            for (int i2 = 0; i2 < length2; i2++) {
                c1i8l.LIZIZ();
            }
        }
    },
    FORMAT_FILL_ARRAY_DATA_PAYLOAD { // from class: com.android.dx.io.instructions.InstructionCodec.36
        @Override // com.android.dx.io.instructions.InstructionCodec
        public void encode(C1I8N c1i8n, C1I8L c1i8l) {
            short s = (short) ((C2376981HuX) c1i8n).LJFF;
            c1i8l.write();
            c1i8l.write();
            c1i8l.LIZIZ();
            if (s != 1) {
                if (s != 2) {
                    if (s != 4) {
                        if (s == 8) {
                            c1i8l.LJIIIZ();
                            return;
                        }
                        StringBuilder sb = StringBuilderCache.get();
                        sb.append("bogus element_width: ");
                        sb.append(C2374501HqX.LIZJ(s));
                        throw new DexException(StringBuilderCache.release(sb));
                    }
                    c1i8l.LJIIIIZZ();
                    return;
                }
                c1i8l.LJII();
                return;
            }
            c1i8l.LJI();
        }

        @Override // com.android.dx.io.instructions.InstructionCodec
        public C1I8N decode(int i, C1I8M c1i8m) {
            int i2 = c1i8m.read();
            int i3 = c1i8m.readInt();
            int i4 = 0;
            boolean z = true;
            if (i2 != 1) {
                if (i2 != 2) {
                    if (i2 != 4) {
                        if (i2 == 8) {
                            long[] jArr = new long[i3];
                            while (i4 < i3) {
                                jArr[i4] = c1i8m.readLong();
                                i4++;
                            }
                            return new C2376981HuX(this, i, jArr, i3, 8);
                        }
                        StringBuilder sb = StringBuilderCache.get();
                        sb.append("bogus element_width: ");
                        sb.append(C2374501HqX.LIZJ(i2));
                        throw new DexException(StringBuilderCache.release(sb));
                    }
                    int[] iArr = new int[i3];
                    while (i4 < i3) {
                        iArr[i4] = c1i8m.readInt();
                        i4++;
                    }
                    return new C2376981HuX(this, i, iArr, i3, 4);
                }
                short[] sArr = new short[i3];
                while (i4 < i3) {
                    sArr[i4] = (short) c1i8m.read();
                    i4++;
                }
                return new C2376981HuX(this, i, sArr, i3, 2);
            }
            byte[] bArr = new byte[i3];
            int i5 = 0;
            while (i4 < i3) {
                if (z) {
                    i5 = c1i8m.read();
                }
                bArr[i4] = (byte) (i5 & 255);
                i5 >>= 8;
                i4++;
                z = !z;
            }
            return new C2376981HuX(this, i, bArr, i3, 1);
        }
    };

    InstructionCodec() {
        throw null;
    }

    public static int byte0(int i) {
        return i & 255;
    }

    public static int byte1(int i) {
        return (i >> 8) & 255;
    }

    public static int nibble0(int i) {
        return i & 15;
    }

    public static int nibble1(int i) {
        return (i >> 4) & 15;
    }

    public static int nibble2(int i) {
        return (i >> 8) & 15;
    }

    public static int nibble3(int i) {
        return (i >> 12) & 15;
    }

    public static short unit0(int i) {
        return (short) i;
    }

    public static short unit0(long j) {
        return (short) j;
    }

    public static short unit1(int i) {
        return (short) (i >> 16);
    }

    public static short unit1(long j) {
        return (short) (j >> 16);
    }

    public static short unit2(long j) {
        return (short) (j >> 32);
    }

    public static short unit3(long j) {
        return (short) (j >> 48);
    }

    public abstract C1I8N decode(int i, C1I8M c1i8m);

    public abstract void encode(C1I8N c1i8n, C1I8L c1i8l);

    public static short asUnsignedUnit(int i) {
        if (((-65536) & i) == 0) {
            return (short) i;
        }
        throw new IllegalArgumentException("bogus unsigned code unit");
    }

    public static void encodeRegisterRange(C1I8N c1i8n, C1I8L c1i8l) {
        codeUnit(c1i8n.LIZ, c1i8n.LJIIJ());
        c1i8n.LIZIZ();
        c1i8l.LIZLLL();
    }

    public static short codeUnit(int i, int i2) {
        if ((i & (-256)) == 0) {
            if ((i2 & (-256)) == 0) {
                return (short) (i | (i2 << 8));
            }
            throw new IllegalArgumentException("bogus highByte");
        }
        throw new IllegalArgumentException("bogus lowByte");
    }

    public static int makeByte(int i, int i2) {
        if ((i & (-16)) == 0) {
            if ((i2 & (-16)) == 0) {
                return i | (i2 << 4);
            }
            throw new IllegalArgumentException("bogus highNibble");
        }
        throw new IllegalArgumentException("bogus lowNibble");
    }

    public static void encodeRegisterList(C1I8N c1i8n, C1I8L c1i8l) {
        codeUnit(c1i8n.LIZ, makeByte(c1i8n.LJI(), c1i8n.LJIIJ()));
        codeUnit(c1i8n.LIZ(), c1i8n.LIZJ(), c1i8n.LJ(), c1i8n.LJFF());
        c1i8l.LIZLLL();
    }

    InstructionCodec(AnonymousClass1 anonymousClass1) {
    }

    public static C1I8N decodeRegisterRange(final InstructionCodec instructionCodec, int i, C1I8M c1i8m) {
        final int iByte0 = byte0(i);
        final int iByte1 = byte1(i);
        final int i2 = c1i8m.read();
        final int i3 = c1i8m.read();
        C2374461HqT.LIZIZ(iByte0);
        return new C1I8N(instructionCodec, iByte0, i2, i3, iByte1) { // from class: X.1HuU
            public final int LJ;
            public final int LJFF;

            @Override // X.C1I8N
            public final int LIZ() {
                return this.LJ;
            }

            @Override // X.C1I8N
            public final int LJIIJ() {
                return this.LJFF;
            }

            {
                this.LJ = i3;
                this.LJFF = iByte1;
            }
        };
    }

    public static C1I8N decodeRegisterList(final InstructionCodec instructionCodec, int i, C1I8M c1i8m) {
        final int iByte0 = byte0(i);
        final int iNibble2 = nibble2(i);
        int iNibble3 = nibble3(i);
        final int i2 = c1i8m.read();
        int i3 = c1i8m.read();
        final int iNibble0 = nibble0(i3);
        final int iNibble1 = nibble1(i3);
        final int iNibble22 = nibble2(i3);
        final int iNibble32 = nibble3(i3);
        C2374461HqT.LIZIZ(iByte0);
        if (iNibble3 != 0) {
            if (iNibble3 != 1) {
                if (iNibble3 != 2) {
                    if (iNibble3 != 3) {
                        if (iNibble3 != 4) {
                            if (iNibble3 == 5) {
                                return new C1I8N(instructionCodec, iByte0, i2, iNibble0, iNibble1, iNibble22, iNibble32, iNibble2) { // from class: X.1HuS
                                    public final int LJ;
                                    public final int LJFF;
                                    public final int LJI;
                                    public final int LJII;
                                    public final int LJIIIIZZ;

                                    @Override // X.C1I8N
                                    public final int LJIIJ() {
                                        return 5;
                                    }

                                    @Override // X.C1I8N
                                    public final int LIZ() {
                                        return this.LJ;
                                    }

                                    @Override // X.C1I8N
                                    public final int LIZJ() {
                                        return this.LJFF;
                                    }

                                    @Override // X.C1I8N
                                    public final int LJ() {
                                        return this.LJI;
                                    }

                                    @Override // X.C1I8N
                                    public final int LJFF() {
                                        return this.LJII;
                                    }

                                    @Override // X.C1I8N
                                    public final int LJI() {
                                        return this.LJIIIIZZ;
                                    }

                                    {
                                        this.LJ = iNibble0;
                                        this.LJFF = iNibble1;
                                        this.LJI = iNibble22;
                                        this.LJII = iNibble32;
                                        this.LJIIIIZZ = iNibble2;
                                    }
                                };
                            }
                            StringBuilder sb = StringBuilderCache.get();
                            sb.append("bogus registerCount: ");
                            sb.append(C2374501HqX.LJI(iNibble3));
                            throw new DexException(StringBuilderCache.release(sb));
                        }
                        return new C1I8N(instructionCodec, iByte0, i2, iNibble0, iNibble1, iNibble22, iNibble32) { // from class: X.1HuT
                            public final int LJ;
                            public final int LJFF;
                            public final int LJI;
                            public final int LJII;

                            @Override // X.C1I8N
                            public final int LJIIJ() {
                                return 4;
                            }

                            @Override // X.C1I8N
                            public final int LIZ() {
                                return this.LJ;
                            }

                            @Override // X.C1I8N
                            public final int LIZJ() {
                                return this.LJFF;
                            }

                            @Override // X.C1I8N
                            public final int LJ() {
                                return this.LJI;
                            }

                            @Override // X.C1I8N
                            public final int LJFF() {
                                return this.LJII;
                            }

                            {
                                this.LJ = iNibble0;
                                this.LJFF = iNibble1;
                                this.LJI = iNibble22;
                                this.LJII = iNibble32;
                            }
                        };
                    }
                    return new C2376971HuW(instructionCodec, iByte0, i2, iNibble0, iNibble1, iNibble22);
                }
                return new C1I8P(instructionCodec, iByte0, i2, 0, 0L, iNibble0, iNibble1);
            }
            return new C1I8O(instructionCodec, iByte0, i2, 0, 0L, iNibble0);
        }
        return new C1I8Q(instructionCodec, iByte0, i2, 0, 0L);
    }

    public static short codeUnit(int i, int i2, int i3, int i4) {
        if ((i & (-16)) == 0) {
            if ((i2 & (-16)) == 0) {
                if ((i3 & (-16)) == 0) {
                    if ((i4 & (-16)) == 0) {
                        return (short) (i | (i2 << 4) | (i3 << 8) | (i4 << 12));
                    }
                    throw new IllegalArgumentException("bogus nibble3");
                }
                throw new IllegalArgumentException("bogus nibble2");
            }
            throw new IllegalArgumentException("bogus nibble1");
        }
        throw new IllegalArgumentException("bogus nibble0");
    }
}

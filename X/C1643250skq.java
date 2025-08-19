package X;

import com.bytedance.memoryx.StringBuilderCache;
import java.util.ArrayList;
import java.util.List;
import kotlin.jvm.internal.Intrinsics;
import okio.ByteString;

/* renamed from: X.0skq, reason: invalid class name and case insensitive filesystem */
/* loaded from: classes27.dex */
public final class C1643250skq {
    public final boolean LIZ;
    public final List<AbstractC21251817zN> LIZIZ = new ArrayList();

    public final C21251717zM LIZ(int i) {
        return new C21251717zM(i, this.LIZIZ);
    }

    public C1643250skq(boolean z) {
        this.LIZ = z;
    }

    public final void LIZIZ(final int i, final byte[] value) {
        Intrinsics.checkNotNullParameter(value, "value");
        if (this.LIZ && value.length == 0) {
            return;
        }
        ((ArrayList) this.LIZIZ).add(new AbstractC21251817zN(i, value) { // from class: X.17zO
            public final byte[] LIZIZ;
            public final int LIZJ;

            @Override // X.AbstractC21251817zN
            public final int LIZIZ() {
                return this.LIZIZ.length;
            }

            @Override // X.AbstractC21251817zN
            public final int LIZJ() {
                return this.LIZJ;
            }

            @Override // X.AbstractC21251817zN
            public final void LIZ(C21137017gr writer) {
                Intrinsics.checkNotNullParameter(writer, "writer");
                byte[] value2 = this.LIZIZ;
                Intrinsics.checkNotNullParameter(value2, "value");
                writer.LIZIZ.writeBytes(ByteString.Companion.of(value2, 0, value2.length));
            }

            {
                Intrinsics.checkNotNullParameter(value, "value");
                this.LIZIZ = value;
                this.LIZJ = 2;
            }
        });
    }

    public final void LIZJ(final int i, final int i2) {
        if (!this.LIZ || i != 0) {
            ((ArrayList) this.LIZIZ).add(new AbstractC21251817zN(i2, i) { // from class: X.17zL
                public final int LIZIZ;
                public final int LIZJ;

                @Override // X.AbstractC21251817zN
                public final int LIZJ() {
                    return 0;
                }

                @Override // X.AbstractC21251817zN
                public final int LIZIZ() {
                    return this.LIZJ;
                }

                @Override // X.AbstractC21251817zN
                public final void LIZ(C21137017gr writer) {
                    Intrinsics.checkNotNullParameter(writer, "writer");
                    int i3 = this.LIZIZ;
                    if (i3 >= 0) {
                        writer.LIZIZ.writeVarint32(i3);
                    } else {
                        writer.LIZIZ.writeVarint64(i3);
                    }
                }

                {
                    this.LIZIZ = i;
                    this.LIZJ = C21252817zX.LIZ(i);
                }
            });
        }
    }

    public final void LIZLLL(final int i, final String value) {
        Intrinsics.checkNotNullParameter(value, "value");
        if (!this.LIZ || value.length() > 0) {
            ((ArrayList) this.LIZIZ).add(new AbstractC21251817zN(i, value) { // from class: X.17zP
                public final String LIZIZ;
                public final int LIZJ;
                public final int LIZLLL;

                @Override // X.AbstractC21251817zN
                public final int LIZIZ() {
                    return this.LIZLLL;
                }

                @Override // X.AbstractC21251817zN
                public final int LIZJ() {
                    return this.LIZJ;
                }

                @Override // X.AbstractC21251817zN
                public final void LIZ(C21137017gr writer) {
                    Intrinsics.checkNotNullParameter(writer, "writer");
                    String value2 = this.LIZIZ;
                    Intrinsics.checkNotNullParameter(value2, "value");
                    writer.LIZIZ.writeString(value2);
                }

                {
                    int i2;
                    char cCharAt;
                    Intrinsics.checkNotNullParameter(value, "value");
                    this.LIZIZ = value;
                    this.LIZJ = 2;
                    int length = value.length();
                    if (length >= 0) {
                        if (length <= value.length()) {
                            long j = 0;
                            int i3 = 0;
                            while (i3 < length) {
                                char cCharAt2 = value.charAt(i3);
                                if (cCharAt2 < 128) {
                                    j++;
                                } else {
                                    if (cCharAt2 < 2048) {
                                        i2 = 2;
                                    } else if (cCharAt2 >= 55296 && cCharAt2 <= 57343) {
                                        int i4 = i3 + 1;
                                        if (i4 < length) {
                                            cCharAt = value.charAt(i4);
                                        } else {
                                            cCharAt = 0;
                                        }
                                        if (cCharAt2 <= 56319 && cCharAt >= 56320 && cCharAt <= 57343) {
                                            j += 4;
                                            i3 += 2;
                                        } else {
                                            j++;
                                            i3 = i4;
                                        }
                                    } else {
                                        i2 = 3;
                                    }
                                    j += i2;
                                }
                                i3++;
                            }
                            this.LIZLLL = (int) j;
                            return;
                        }
                        StringBuilder sb = StringBuilderCache.get();
                        sb.append("endIndex > string.length: ");
                        sb.append(length);
                        sb.append(" > ");
                        sb.append(value.length());
                        String strRelease = StringBuilderCache.release(sb);
                        strRelease.toString();
                        throw new IllegalArgumentException(strRelease);
                    }
                    StringBuilder sb2 = StringBuilderCache.get();
                    sb2.append("endIndex < beginIndex: ");
                    sb2.append(length);
                    sb2.append(" < ");
                    sb2.append(0);
                    String strRelease2 = StringBuilderCache.release(sb2);
                    strRelease2.toString();
                    throw new IllegalArgumentException(strRelease2);
                }
            });
        }
    }
}

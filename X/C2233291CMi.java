package X;

import android.content.ClipData;
import android.net.Uri;
import android.os.Bundle;
import android.view.ContentInfo;
import androidx.core.util.Preconditions;
import androidx.core.view.ContentInfoCompat;
import com.bytedance.memoryx.StringBuilderCache;

/* renamed from: X.1CMi, reason: invalid class name and case insensitive filesystem */
/* loaded from: classes43.dex */
public final class C2233291CMi implements C1CMY {
    public ClipData LIZ;
    public final int LIZIZ;
    public int LIZJ;
    public Uri LIZLLL;
    public Bundle LJ;

    @Override // X.C1CMY
    public final ContentInfoCompat build() {
        return new ContentInfoCompat(new InterfaceC2233331CMm(this) { // from class: X.1CMj
            public final ClipData LIZ;
            public final int LIZIZ;
            public final int LIZJ;
            public final Uri LIZLLL;
            public final Bundle LJ;

            @Override // X.InterfaceC2233331CMm
            public final ContentInfo LIZJ() {
                return null;
            }

            @Override // X.InterfaceC2233331CMm
            public final Uri LIZ() {
                return this.LIZLLL;
            }

            @Override // X.InterfaceC2233331CMm
            public final ClipData LIZIZ() {
                return this.LIZ;
            }

            @Override // X.InterfaceC2233331CMm
            public final Bundle getExtras() {
                return this.LJ;
            }

            @Override // X.InterfaceC2233331CMm
            public final int getFlags() {
                return this.LIZJ;
            }

            @Override // X.InterfaceC2233331CMm
            public final int getSource() {
                return this.LIZIZ;
            }

            public final String toString() {
                String strValueOf;
                String strValueOf2;
                String strRelease;
                StringBuilder sb = StringBuilderCache.get();
                sb.append("ContentInfoCompat{clip=");
                sb.append(this.LIZ.getDescription());
                sb.append(", source=");
                int i = this.LIZIZ;
                if (i != 0) {
                    if (i != 1) {
                        if (i != 2) {
                            if (i != 3) {
                                if (i != 4) {
                                    if (i != 5) {
                                        strValueOf = String.valueOf(i);
                                    } else {
                                        strValueOf = "SOURCE_PROCESS_TEXT";
                                    }
                                } else {
                                    strValueOf = "SOURCE_AUTOFILL";
                                }
                            } else {
                                strValueOf = "SOURCE_DRAG_AND_DROP";
                            }
                        } else {
                            strValueOf = "SOURCE_INPUT_METHOD";
                        }
                    } else {
                        strValueOf = "SOURCE_CLIPBOARD";
                    }
                } else {
                    strValueOf = "SOURCE_APP";
                }
                sb.append(strValueOf);
                sb.append(", flags=");
                int i2 = this.LIZJ;
                if ((i2 & 1) != 0) {
                    strValueOf2 = "FLAG_CONVERT_TO_PLAIN_TEXT";
                } else {
                    strValueOf2 = String.valueOf(i2);
                }
                sb.append(strValueOf2);
                String str = "";
                if (this.LIZLLL == null) {
                    strRelease = "";
                } else {
                    StringBuilder sb2 = StringBuilderCache.get();
                    sb2.append(", hasLinkUri(");
                    sb2.append(this.LIZLLL.toString().length());
                    sb2.append(")");
                    strRelease = StringBuilderCache.release(sb2);
                }
                sb.append(strRelease);
                if (this.LJ != null) {
                    str = ", hasExtras";
                }
                sb.append(str);
                sb.append("}");
                return StringBuilderCache.release(sb);
            }

            {
                ClipData clipData = this.LIZ;
                clipData.getClass();
                this.LIZ = clipData;
                int i = this.LIZIZ;
                Preconditions.LIZIZ(i, 0, 5, "source");
                this.LIZIZ = i;
                int i2 = this.LIZJ;
                if ((i2 & 1) == i2) {
                    this.LIZJ = i2;
                    this.LIZLLL = this.LIZLLL;
                    this.LJ = this.LJ;
                } else {
                    StringBuilder sb = StringBuilderCache.get();
                    sb.append("Requested flags 0x");
                    sb.append(Integer.toHexString(i2));
                    sb.append(", but only 0x");
                    sb.append(Integer.toHexString(1));
                    sb.append(" are allowed");
                    throw new IllegalArgumentException(StringBuilderCache.release(sb));
                }
            }
        });
    }

    @Override // X.C1CMY
    public final void LIZ(Uri uri) {
        this.LIZLLL = uri;
    }

    @Override // X.C1CMY
    public final void LIZIZ(ClipData clipData) {
        this.LIZ = clipData;
    }

    @Override // X.C1CMY
    public final void setExtras(Bundle bundle) {
        this.LJ = bundle;
    }

    @Override // X.C1CMY
    public final void setFlags(int i) {
        this.LIZJ = i;
    }

    public C2233291CMi(ContentInfoCompat contentInfoCompat) {
        this.LIZ = contentInfoCompat.getClip();
        this.LIZIZ = contentInfoCompat.getSource();
        this.LIZJ = contentInfoCompat.LIZ.getFlags();
        this.LIZLLL = contentInfoCompat.LIZ.LIZ();
        this.LJ = contentInfoCompat.LIZ.getExtras();
    }

    public C2233291CMi(ClipData clipData, int i) {
        this.LIZ = clipData;
        this.LIZIZ = i;
    }
}

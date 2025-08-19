package X;

import com.ss.android.ugc.aweme.editSticker.model.StickerItemModel;
import com.ss.android.ugc.bytex.async.stack.broken_chain.CallbackRunnable;
import com.ss.android.ugc.gamora.editor.v2.sticker.interact2.runtime.sticker.hashtag.HashTagSticker;
import com.ss.android.ugc.tools.sticker.container.StickerContainer;
import com.ss.android.ugc.tools.sticker.manager.BaseSticker;
import com.ss.android.ugc.tools.sticker.text.v2.TextStickerV2;
import kotlin.jvm.internal.Intrinsics;
import t.TimonTransmit;

/* renamed from: X.0SmN, reason: invalid class name and case insensitive filesystem */
/* loaded from: classes10.dex */
public final class C735480SmN {
    public static C0SE1 LIZ(BaseSticker sticker) {
        Intrinsics.checkNotNullParameter(sticker, "sticker");
        if (sticker instanceof C733480Sj9) {
            final C733480Sj9 c733480Sj9 = (C733480Sj9) sticker;
            if (!C732820Si5.LJ(c733480Sj9)) {
                return new C0SE1<C733480Sj9>(c733480Sj9) { // from class: X.0Sic
                    public final C733480Sj9 LIZ;

                    @Override // X.C0SE1
                    public final StickerItemModel LIZJ(int i) {
                        return C733080SiV.LIZ(this.LIZ, i);
                    }

                    {
                        Intrinsics.checkNotNullParameter(c733480Sj9, "sticker");
                        this.LIZ = c733480Sj9;
                    }

                    @Override // X.C0SE1
                    public final StickerItemModel LIZ(int i, StickerContainer stickerContainer) {
                        return C733080SiV.LIZ(this.LIZ, i);
                    }

                    @Override // X.C0SE1
                    public final StickerItemModel LIZIZ(int i, int i2, int i3, String dir) {
                        Intrinsics.checkNotNullParameter(dir, "dir");
                        return C733080SiV.LIZ(this.LIZ, i);
                    }
                };
            }
        }
        if (sticker instanceof TextStickerV2) {
            return new C735490SmO((TextStickerV2) sticker);
        }
        if ((sticker instanceof C733600SjL) && !(sticker instanceof C733610SjM)) {
            final C733600SjL c733600SjL = (C733600SjL) sticker;
            return new C0SE1<C733600SjL>(c733600SjL) { // from class: X.0SjI
                public final C733600SjL LIZ;

                @Override // X.C0SE1
                public final StickerItemModel LIZJ(int i) {
                    return C733560SjH.LIZIZ(this.LIZ, i);
                }

                {
                    Intrinsics.checkNotNullParameter(c733600SjL, "sticker");
                    this.LIZ = c733600SjL;
                }

                @Override // X.C0SE1
                public final StickerItemModel LIZ(int i, StickerContainer stickerContainer) {
                    return C733560SjH.LIZIZ(this.LIZ, i);
                }

                @Override // X.C0SE1
                public final StickerItemModel LIZIZ(int i, int i2, int i3, String dir) {
                    Intrinsics.checkNotNullParameter(dir, "dir");
                    return C733560SjH.LIZIZ(this.LIZ, i);
                }
            };
        }
        if (sticker instanceof HashTagSticker) {
            final HashTagSticker hashTagSticker = (HashTagSticker) sticker;
            return new C0SE1<HashTagSticker>(hashTagSticker) { // from class: X.0Smc
                public final HashTagSticker LIZ;

                {
                    Intrinsics.checkNotNullParameter(hashTagSticker, "sticker");
                    this.LIZ = hashTagSticker;
                }

                @Override // X.C0SE1
                public final StickerItemModel LIZJ(int i) {
                    return C739010Ss4.LJ(this.LIZ, i, "");
                }

                @Override // X.C0SE1
                public final StickerItemModel LIZ(int i, StickerContainer stickerContainer) {
                    return C739010Ss4.LJ(this.LIZ, i, String.valueOf(System.currentTimeMillis()));
                }

                @Override // X.C0SE1
                public final StickerItemModel LIZIZ(int i, int i2, int i3, String dir) {
                    Intrinsics.checkNotNullParameter(dir, "dir");
                    String strLLIILZL = this.LIZ.LLIILZL(i, i2, i3, dir);
                    if (strLLIILZL == null) {
                        return null;
                    }
                    return C739010Ss4.LJ(this.LIZ, i, strLLIILZL);
                }
            };
        }
        if (sticker instanceof C737040Sot) {
            final C737040Sot c737040Sot = (C737040Sot) sticker;
            return new C0SE1<C737040Sot>(c737040Sot) { // from class: X.0Smb
                public final C737040Sot LIZ;

                {
                    Intrinsics.checkNotNullParameter(c737040Sot, "sticker");
                    this.LIZ = c737040Sot;
                }

                @Override // X.C0SE1
                public final StickerItemModel LIZJ(int i) {
                    return C738640SrT.LIZLLL(this.LIZ, i, "");
                }

                @Override // X.C0SE1
                public final StickerItemModel LIZ(int i, StickerContainer stickerContainer) {
                    return C738640SrT.LIZLLL(this.LIZ, i, String.valueOf(System.currentTimeMillis()));
                }

                @Override // X.C0SE1
                public final StickerItemModel LIZIZ(int i, int i2, int i3, String dir) {
                    Intrinsics.checkNotNullParameter(dir, "dir");
                    String strLLIILZL = this.LIZ.LLIILZL(i, i2, i3, dir);
                    if (strLLIILZL == null) {
                        return null;
                    }
                    return C738640SrT.LIZLLL(this.LIZ, i, strLLIILZL);
                }
            };
        }
        if (sticker instanceof C734880SlP) {
            final C734880SlP c734880SlP = (C734880SlP) sticker;
            return new C0SE1<C734880SlP>(c734880SlP) { // from class: X.0SmM
                public final C734880SlP LIZ;

                @Override // X.C0SE1
                public final StickerItemModel LIZJ(int i) {
                    return C735440SmJ.LIZIZ(this.LIZ, i);
                }

                {
                    Intrinsics.checkNotNullParameter(c734880SlP, "sticker");
                    this.LIZ = c734880SlP;
                }

                @Override // X.C0SE1
                public final StickerItemModel LIZ(int i, StickerContainer stickerContainer) {
                    return C735440SmJ.LIZIZ(this.LIZ, i);
                }

                @Override // X.C0SE1
                public final StickerItemModel LIZIZ(int i, int i2, int i3, String dir) {
                    Intrinsics.checkNotNullParameter(dir, "dir");
                    return C735440SmJ.LIZIZ(this.LIZ, i);
                }
            };
        }
        if (sticker instanceof C737070Sow) {
            final C737070Sow c737070Sow = (C737070Sow) sticker;
            return new C0SE1<C737070Sow>(c737070Sow) { // from class: X.0SmZ
                public final C737070Sow LIZ;

                {
                    Intrinsics.checkNotNullParameter(c737070Sow, "sticker");
                    this.LIZ = c737070Sow;
                }

                @Override // X.C0SE1
                public final StickerItemModel LIZJ(int i) {
                    return C739670St8.LIZJ(this.LIZ, i, "");
                }

                @Override // X.C0SE1
                public final StickerItemModel LIZ(int i, StickerContainer stickerContainer) {
                    return C739670St8.LIZJ(this.LIZ, i, String.valueOf(System.currentTimeMillis()));
                }

                @Override // X.C0SE1
                public final StickerItemModel LIZIZ(int i, int i2, int i3, String dir) {
                    Intrinsics.checkNotNullParameter(dir, "dir");
                    final C737070Sow c737070Sow2 = this.LIZ;
                    c737070Sow2.getClass();
                    TimonTransmit.android_view_View_post(((C739190SsM) c737070Sow2.N.getValue()).LIZIZ, new Runnable() { // from class: X.0Sma
                        public CallbackRunnable _d_p;

                        @Override // java.lang.Runnable
                        public final void run() {
                            c737070Sow2.LLFF(false);
                        }
                    });
                    String strLIZ = ((C739190SsM) c737070Sow2.N.getValue()).LIZ(i, i2, i3, dir, false);
                    if (strLIZ == null) {
                        return null;
                    }
                    return C739670St8.LIZJ(this.LIZ, i, strLIZ);
                }
            };
        }
        return null;
    }
}

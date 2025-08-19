package X;

import android.graphics.Bitmap;
import android.text.TextUtils;
import android.view.View;
import android.view.ViewGroup;
import android.widget.RelativeLayout;
import com.GlobalProxyLancet;
import com.bytedance.common.profilesdk.ProfileManager;
import com.bytedance.ies.dmt.ui.widget.DmtTextView;
import com.bytedance.lighten.core.Lighten;
import com.bytedance.lighten.core.LightenImageRequestBuilder;
import com.bytedance.lighten.loader.SmartImageView;
import com.bytedance.qss.common.catcher.CatcherTrace;
import com.ss.android.ugc.aweme.discover.model.suggest.CommentExtraInfo;
import com.ss.android.ugc.aweme.discover.model.suggest.Params;
import com.ss.android.ugc.aweme.discover.model.suggest.Word;
import com.ss.android.ugc.aweme.search.entrance.poi.search.searchbar.PoiSearchBar;
import java.util.LinkedHashSet;
import java.util.Set;
import kotlin.Lazy;
import kotlin.LazyKt__LazyJVMKt;
import kotlin.jvm.internal.ALambdaS857S0100000_26;
import kotlin.jvm.internal.Intrinsics;

/* renamed from: X.0gwv, reason: invalid class name and case insensitive filesystem */
/* loaded from: classes20.dex */
public final class C1189460gwv {
    public final View LIZ;
    public final Lazy LIZIZ;
    public final Set<AbstractC1189430gws> LIZJ;

    public C1189460gwv(final PoiSearchBar itemView) {
        Intrinsics.checkNotNullParameter(itemView, "itemView");
        this.LIZ = itemView;
        this.LIZIZ = LazyKt__LazyJVMKt.lazy(new ALambdaS857S0100000_26(this, 879));
        LinkedHashSet linkedHashSet = new LinkedHashSet();
        linkedHashSet.add(new AbstractC1189430gws(itemView) { // from class: X.0gwr
            public final Lazy LIZLLL;

            public final SmartImageView LJIIIIZZ() {
                return (SmartImageView) this.LIZLLL.getValue();
            }

            @Override // X.AbstractC1189430gws
            public final void LJFF() {
                ViewGroup.LayoutParams layoutParams;
                ViewGroup.LayoutParams layoutParams2;
                super.LJFF();
                SmartImageView smartImageViewLJIIIIZZ = LJIIIIZZ();
                if (smartImageViewLJIIIIZZ != null) {
                    smartImageViewLJIIIIZZ.setVisibility(8);
                }
                SmartImageView smartImageViewLJIIIIZZ2 = LJIIIIZZ();
                if (smartImageViewLJIIIIZZ2 != null && (layoutParams2 = smartImageViewLJIIIIZZ2.getLayoutParams()) != null) {
                    layoutParams2.height = -2;
                }
                SmartImageView smartImageViewLJIIIIZZ3 = LJIIIIZZ();
                if (smartImageViewLJIIIIZZ3 != null && (layoutParams = smartImageViewLJIIIIZZ3.getLayoutParams()) != null) {
                    layoutParams.width = -2;
                }
            }

            /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
            {
                super(itemView);
                Intrinsics.checkNotNullParameter(itemView, "itemView");
                this.LIZLLL = LazyKt__LazyJVMKt.lazy(new ALambdaS857S0100000_26((View) itemView, 878));
            }

            @Override // X.AbstractC1189430gws
            public final boolean LJI(Word word) {
                String tagType;
                CommentExtraInfo extraInfo;
                CommentExtraInfo extraInfo2;
                Intrinsics.checkNotNullParameter(word, "word");
                Params params = word.getParams();
                String iconIsDynamic = null;
                if (params != null && (extraInfo2 = params.getExtraInfo()) != null) {
                    tagType = extraInfo2.getTagType();
                } else {
                    tagType = null;
                }
                if (Intrinsics.areEqual(tagType, "icon")) {
                    Params params2 = word.getParams();
                    if (params2 != null && (extraInfo = params2.getExtraInfo()) != null) {
                        iconIsDynamic = extraInfo.getIconIsDynamic();
                    }
                    if (Intrinsics.areEqual(iconIsDynamic, ProfileManager.VERSION)) {
                        return super.LJI(word);
                    }
                    return false;
                }
                return false;
            }

            @Override // X.AbstractC1189430gws
            public final float LIZLLL(Word word) throws NumberFormatException {
                int i;
                CommentExtraInfo extraInfo;
                String iconHeight;
                CommentExtraInfo extraInfo2;
                Intrinsics.checkNotNullParameter(word, "word");
                String iconWidth = null;
                int i2 = 0;
                try {
                    Params params = word.getParams();
                    if (params != null && (extraInfo2 = params.getExtraInfo()) != null) {
                        iconHeight = extraInfo2.getIconHeight();
                    } else {
                        iconHeight = null;
                    }
                    i = Integer.parseInt(iconHeight);
                } catch (Exception e) {
                    CatcherTrace.reportThrowable(e, "c.s.a.u.aw.sea.ent.p.sea.sea1.lab.dyn9", "glabwid1", "java/lang/Exception", ProfileManager.VERSION);
                    i = 0;
                }
                try {
                    Params params2 = word.getParams();
                    if (params2 != null && (extraInfo = params2.getExtraInfo()) != null) {
                        iconWidth = extraInfo.getIconWidth();
                    }
                    i2 = Integer.parseInt(iconWidth);
                } catch (Exception e2) {
                    CatcherTrace.reportThrowable(e2, "c.s.a.u.aw.sea.ent.p.sea.sea1.lab.dyn9", "glabwid1", "java/lang/Exception", ProfileManager.VERSION);
                }
                float fLIZIZ = (int) C085A.LIZIZ(i);
                return (((1.0f * fLIZIZ) / fLIZIZ) * ((int) C085A.LIZIZ(i2))) + LIZJ(word);
            }

            /* JADX WARN: Multi-variable type inference failed */
            /* JADX WARN: Type inference failed for: r2v0, types: [java.lang.String] */
            /* JADX WARN: Type inference failed for: r2v5, types: [int] */
            @Override // X.AbstractC1189430gws
            public final void LJII(Word word) throws NumberFormatException {
                int i;
                int i2;
                ViewGroup.LayoutParams layoutParams;
                int paddingStart;
                ViewGroup.LayoutParams layoutParams2;
                ViewGroup.LayoutParams layoutParams3;
                ViewGroup.LayoutParams layoutParams4;
                CommentExtraInfo extraInfo;
                String iconWidth;
                CommentExtraInfo extraInfo2;
                String iconHeight;
                CommentExtraInfo extraInfo3;
                String str = "c.s.a.u.aw.sea.ent.p.sea.sea1.lab.dyn9";
                Intrinsics.checkNotNullParameter(word, "word");
                if (LJIIIIZZ() == null) {
                    return;
                }
                String iconUrl = null;
                int paddingEnd = 0;
                try {
                    Params params = word.getParams();
                    if (params != null && (extraInfo3 = params.getExtraInfo()) != null) {
                        iconHeight = extraInfo3.getIconHeight();
                    } else {
                        iconHeight = null;
                    }
                    i = Integer.parseInt(iconHeight);
                } catch (Exception e) {
                    CatcherTrace.reportThrowable(e, "c.s.a.u.aw.sea.ent.p.sea.sea1.lab.dyn9", "s", "java/lang/Exception", ProfileManager.VERSION);
                    i = 0;
                }
                try {
                    Params params2 = word.getParams();
                    if (params2 != null && (extraInfo2 = params2.getExtraInfo()) != null) {
                        iconWidth = extraInfo2.getIconWidth();
                    } else {
                        iconWidth = null;
                    }
                    str = Integer.parseInt(iconWidth);
                    i2 = str;
                } catch (Exception e2) {
                    CatcherTrace.reportThrowable(e2, str, "s", "java/lang/Exception", ProfileManager.VERSION);
                    i2 = 0;
                }
                int iLIZIZ = (int) C085A.LIZIZ(i);
                float f = iLIZIZ;
                int iLIZIZ2 = (int) (((1.0f * f) / f) * ((int) C085A.LIZIZ(i2)));
                Params params3 = word.getParams();
                if (params3 != null && (extraInfo = params3.getExtraInfo()) != null) {
                    iconUrl = extraInfo.getIconUrl();
                }
                if (!TextUtils.isEmpty(iconUrl)) {
                    super.LJII(word);
                    RelativeLayout relativeLayoutLIZ = LIZ();
                    if (relativeLayoutLIZ != null) {
                        relativeLayoutLIZ.setVisibility(0);
                    }
                    RelativeLayout relativeLayoutLIZ2 = LIZ();
                    if (relativeLayoutLIZ2 != null && (layoutParams4 = relativeLayoutLIZ2.getLayoutParams()) != null) {
                        layoutParams4.height = -2;
                    }
                    RelativeLayout relativeLayoutLIZ3 = LIZ();
                    if (relativeLayoutLIZ3 != null && (layoutParams3 = relativeLayoutLIZ3.getLayoutParams()) != null) {
                        layoutParams3.width = -2;
                    }
                    SmartImageView smartImageViewLJIIIIZZ = LJIIIIZZ();
                    if (smartImageViewLJIIIIZZ != null) {
                        smartImageViewLJIIIIZZ.setVisibility(0);
                    }
                    SmartImageView smartImageViewLJIIIIZZ2 = LJIIIIZZ();
                    if (smartImageViewLJIIIIZZ2 != null && (layoutParams2 = smartImageViewLJIIIIZZ2.getLayoutParams()) != null) {
                        layoutParams2.height = iLIZIZ;
                    }
                    SmartImageView smartImageViewLJIIIIZZ3 = LJIIIIZZ();
                    if (smartImageViewLJIIIIZZ3 != null && (layoutParams = smartImageViewLJIIIIZZ3.getLayoutParams()) != null) {
                        RelativeLayout relativeLayoutLIZ4 = LIZ();
                        if (relativeLayoutLIZ4 != null) {
                            paddingStart = relativeLayoutLIZ4.getPaddingStart();
                        } else {
                            paddingStart = 0;
                        }
                        int i3 = paddingStart + iLIZIZ2;
                        RelativeLayout relativeLayoutLIZ5 = LIZ();
                        if (relativeLayoutLIZ5 != null) {
                            paddingEnd = relativeLayoutLIZ5.getPaddingEnd();
                        }
                        layoutParams.width = i3 + paddingEnd;
                    }
                    LightenImageRequestBuilder lightenImageRequestBuilderLoad = Lighten.load((Object) iconUrl);
                    lightenImageRequestBuilderLoad.resize(iLIZIZ, iLIZIZ2);
                    lightenImageRequestBuilderLoad.bitmapConfig(Bitmap.Config.ARGB_8888);
                    lightenImageRequestBuilderLoad.autoPlayAnimations(true);
                    lightenImageRequestBuilderLoad.into(LJIIIIZZ());
                    lightenImageRequestBuilderLoad.display();
                }
            }
        });
        linkedHashSet.add(new AbstractC1189430gws(itemView) { // from class: X.0gwu
            public final Lazy LIZLLL;

            public final DmtTextView LJIIIIZZ() {
                return (DmtTextView) this.LIZLLL.getValue();
            }

            @Override // X.AbstractC1189430gws
            public final void LJFF() {
                super.LJFF();
                RelativeLayout relativeLayoutLIZ = LIZ();
                if (relativeLayoutLIZ != null) {
                    relativeLayoutLIZ.setBackground(null);
                }
                DmtTextView dmtTextViewLJIIIIZZ = LJIIIIZZ();
                if (dmtTextViewLJIIIIZZ != null) {
                    dmtTextViewLJIIIIZZ.setVisibility(8);
                }
            }

            /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
            {
                super(itemView);
                Intrinsics.checkNotNullParameter(itemView, "itemView");
                this.LIZLLL = LazyKt__LazyJVMKt.lazy(new ALambdaS857S0100000_26((View) itemView, 881));
            }

            @Override // X.AbstractC1189430gws
            public final boolean LJI(Word word) {
                String tagType;
                CommentExtraInfo extraInfo;
                Intrinsics.checkNotNullParameter(word, "word");
                Params params = word.getParams();
                if (params != null && (extraInfo = params.getExtraInfo()) != null) {
                    tagType = extraInfo.getTagType();
                } else {
                    tagType = null;
                }
                if (Intrinsics.areEqual(tagType, "tag_var_text")) {
                    return super.LJI(word);
                }
                return false;
            }

            /* JADX WARN: Removed duplicated region for block: B:32:0x006c A[Catch: Exception -> 0x007b, TryCatch #0 {Exception -> 0x007b, blocks: (B:11:0x0022, B:13:0x0029, B:15:0x002f, B:17:0x0035, B:19:0x0047, B:21:0x004f, B:22:0x0053, B:24:0x005a, B:26:0x0060, B:32:0x006c, B:33:0x0070, B:34:0x0074), top: B:39:0x0022 }] */
            @Override // X.AbstractC1189430gws
            /*
                Code decompiled incorrectly, please refer to instructions dump.
                To view partially-correct add '--show-bad-code' argument
            */
            public final float LIZLLL(com.ss.android.ugc.aweme.discover.model.suggest.Word r7) {
                /*
                    r6 = this;
                    java.lang.String r0 = "word"
                    kotlin.jvm.internal.Intrinsics.checkNotNullParameter(r7, r0)
                    com.bytedance.ies.dmt.ui.widget.DmtTextView r0 = r6.LJIIIIZZ()
                    r4 = 0
                    if (r0 == 0) goto L20
                    int r0 = X.C1189480gwx.LIZIZ(r0)
                L10:
                    float r5 = (float) r0
                    com.bytedance.ies.dmt.ui.widget.DmtTextView r0 = r6.LJIIIIZZ()
                    if (r0 == 0) goto L1e
                    int r0 = X.C1189480gwx.LIZ(r0)
                L1b:
                    float r0 = (float) r0
                    float r5 = r5 + r0
                    goto L22
                L1e:
                    r0 = 0
                    goto L1b
                L20:
                    r0 = 0
                    goto L10
                L22:
                    com.ss.android.ugc.aweme.discover.model.suggest.Params r0 = r7.getParams()     // Catch: java.lang.Exception -> L7b
                    r3 = 0
                    if (r0 == 0) goto L8a
                    com.ss.android.ugc.aweme.discover.model.suggest.CommentExtraInfo r0 = r0.getExtraInfo()     // Catch: java.lang.Exception -> L7b
                    if (r0 == 0) goto L8a
                    java.lang.String r2 = r0.getIconText()     // Catch: java.lang.Exception -> L7b
                    if (r2 == 0) goto L8a
                    com.google.gson.Gson r1 = r6.LIZIZ()     // Catch: java.lang.Exception -> L7b
                    java.lang.Class<com.ss.android.ugc.aweme.discover.model.suggest.IconTextSegment> r0 = com.ss.android.ugc.aweme.discover.model.suggest.IconTextSegment.class
                    java.lang.Object r0 = r1.fromJson(r2, r0)     // Catch: java.lang.Exception -> L7b
                    com.ss.android.ugc.aweme.discover.model.suggest.IconTextSegment r0 = (com.ss.android.ugc.aweme.discover.model.suggest.IconTextSegment) r0     // Catch: java.lang.Exception -> L7b
                    java.util.List r0 = r0.getSegments()     // Catch: java.lang.Exception -> L7b
                    if (r0 == 0) goto L67
                    java.lang.Object r2 = kotlin.collections.CollectionsKt.getOrNull(r0, r4)     // Catch: java.lang.Exception -> L7b
                    com.ss.android.ugc.aweme.discover.model.suggest.IconText r2 = (com.ss.android.ugc.aweme.discover.model.suggest.IconText) r2     // Catch: java.lang.Exception -> L7b
                    if (r2 == 0) goto L68
                    java.lang.String r0 = r2.getWords()     // Catch: java.lang.Exception -> L7b
                L53:
                    boolean r1 = android.text.TextUtils.isEmpty(r0)     // Catch: java.lang.Exception -> L7b
                    r0 = 0
                    if (r1 != 0) goto L74
                    com.bytedance.ies.dmt.ui.widget.DmtTextView r1 = r6.LJIIIIZZ()     // Catch: java.lang.Exception -> L7b
                    if (r1 == 0) goto L74
                    android.text.TextPaint r1 = r1.getPaint()     // Catch: java.lang.Exception -> L7b
                    if (r1 == 0) goto L74
                    goto L6a
                L67:
                    r2 = r3
                L68:
                    r0 = r3
                    goto L53
                L6a:
                    if (r2 == 0) goto L70
                    java.lang.String r3 = r2.getWords()     // Catch: java.lang.Exception -> L7b
                L70:
                    float r0 = r1.measureText(r3)     // Catch: java.lang.Exception -> L7b
                L74:
                    float r5 = r5 + r0
                    float r0 = r6.LIZJ(r7)     // Catch: java.lang.Exception -> L7b
                    float r5 = r5 + r0
                    return r5
                L7b:
                    r4 = move-exception
                    java.lang.String r3 = "java/lang/Exception"
                    java.lang.String r2 = "1"
                    java.lang.String r1 = "c.s.a.u.aw.sea.ent.p.sea.sea1.lab.tag4"
                    java.lang.String r0 = "glabwid1"
                    com.bytedance.qss.common.catcher.CatcherTrace.reportThrowable(r4, r1, r0, r3, r2)
                    com.GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ThrowableLancet_thrPrintStackTrace(r4)
                L8a:
                    return r5
                */
                throw new UnsupportedOperationException("Method not decompiled: X.C1189450gwu.LIZLLL(com.ss.android.ugc.aweme.discover.model.suggest.Word):float");
            }

            /* JADX WARN: Removed duplicated region for block: B:126:? A[RETURN, SYNTHETIC] */
            /* JADX WARN: Removed duplicated region for block: B:24:0x0057 A[PHI: r1
              0x0057: PHI (r1v2 com.ss.android.ugc.aweme.discover.model.suggest.IconTextSegment) = 
              (r1v1 com.ss.android.ugc.aweme.discover.model.suggest.IconTextSegment)
              (r1v5 com.ss.android.ugc.aweme.discover.model.suggest.IconTextSegment)
              (r1v5 com.ss.android.ugc.aweme.discover.model.suggest.IconTextSegment)
             binds: [B:23:0x0051, B:15:0x003b, B:17:0x0041] A[DONT_GENERATE, DONT_INLINE]] */
            /* JADX WARN: Removed duplicated region for block: B:27:0x005e  */
            /* JADX WARN: Removed duplicated region for block: B:29:0x0063  */
            /* JADX WARN: Removed duplicated region for block: B:32:0x006d  */
            /* JADX WARN: Removed duplicated region for block: B:44:0x008d  */
            /* JADX WARN: Removed duplicated region for block: B:47:0x0095  */
            /* JADX WARN: Removed duplicated region for block: B:80:0x0103 A[Catch: Exception -> 0x019c, PHI: r11
              0x0103: PHI (r11v5 java.util.List<java.lang.String>) = (r11v0 java.util.List<java.lang.String>), (r11v6 java.util.List<java.lang.String>) binds: [B:79:0x0101, B:77:0x00fa] A[DONT_GENERATE, DONT_INLINE], TryCatch #1 {Exception -> 0x019c, blocks: (B:48:0x0097, B:50:0x009d, B:52:0x00a3, B:56:0x00ad, B:59:0x00b7, B:61:0x00bd, B:64:0x00c3, B:66:0x00c9, B:67:0x00d4, B:69:0x00da, B:71:0x00e0, B:72:0x00e7, B:74:0x00ed, B:76:0x00f6, B:80:0x0103, B:82:0x0109, B:83:0x0111, B:85:0x0117, B:90:0x012b, B:92:0x012e, B:93:0x0132, B:95:0x0139, B:97:0x013f, B:98:0x014e, B:100:0x0154, B:101:0x0166, B:103:0x0174, B:104:0x017b, B:105:0x017e, B:107:0x0185, B:109:0x018b, B:110:0x018d, B:112:0x0193, B:114:0x0199, B:89:0x0127, B:86:0x0120, B:78:0x00fc, B:58:0x00b3, B:45:0x008f), top: B:121:0x008f }] */
            /* JADX WARN: Removed duplicated region for block: B:86:0x0120 A[Catch: Exception -> 0x019c, PHI: r11
              0x0120: PHI (r11v1 java.util.List<java.lang.String>) = (r11v0 java.util.List<java.lang.String>), (r11v5 java.util.List<java.lang.String>) binds: [B:79:0x0101, B:81:0x0107] A[DONT_GENERATE, DONT_INLINE], TryCatch #1 {Exception -> 0x019c, blocks: (B:48:0x0097, B:50:0x009d, B:52:0x00a3, B:56:0x00ad, B:59:0x00b7, B:61:0x00bd, B:64:0x00c3, B:66:0x00c9, B:67:0x00d4, B:69:0x00da, B:71:0x00e0, B:72:0x00e7, B:74:0x00ed, B:76:0x00f6, B:80:0x0103, B:82:0x0109, B:83:0x0111, B:85:0x0117, B:90:0x012b, B:92:0x012e, B:93:0x0132, B:95:0x0139, B:97:0x013f, B:98:0x014e, B:100:0x0154, B:101:0x0166, B:103:0x0174, B:104:0x017b, B:105:0x017e, B:107:0x0185, B:109:0x018b, B:110:0x018d, B:112:0x0193, B:114:0x0199, B:89:0x0127, B:86:0x0120, B:78:0x00fc, B:58:0x00b3, B:45:0x008f), top: B:121:0x008f }] */
            @Override // X.AbstractC1189430gws
            /*
                Code decompiled incorrectly, please refer to instructions dump.
                To view partially-correct add '--show-bad-code' argument
            */
            public final void LJII(com.ss.android.ugc.aweme.discover.model.suggest.Word r15) {
                /*
                    Method dump skipped, instructions count: 417
                    To view this dump add '--comments-level debug' option
                */
                throw new UnsupportedOperationException("Method not decompiled: X.C1189450gwu.LJII(com.ss.android.ugc.aweme.discover.model.suggest.Word):void");
            }
        });
        linkedHashSet.add(new AbstractC1189430gws(itemView) { // from class: X.0gwt
            public final Lazy LIZLLL;

            @Override // X.AbstractC1189430gws
            public final void LJFF() {
                ViewGroup.LayoutParams layoutParams;
                ViewGroup.MarginLayoutParams marginLayoutParams;
                ViewGroup.LayoutParams layoutParams2;
                ViewGroup.LayoutParams layoutParams3;
                super.LJFF();
                RelativeLayout relativeLayoutLIZ = LIZ();
                ViewGroup.MarginLayoutParams marginLayoutParams2 = null;
                if (relativeLayoutLIZ != null) {
                    relativeLayoutLIZ.setBackground(null);
                }
                RelativeLayout relativeLayoutLIZ2 = LIZ();
                if (relativeLayoutLIZ2 != null && (layoutParams3 = relativeLayoutLIZ2.getLayoutParams()) != null) {
                    layoutParams3.height = -2;
                }
                RelativeLayout relativeLayoutLIZ3 = LIZ();
                if (relativeLayoutLIZ3 != null && (layoutParams2 = relativeLayoutLIZ3.getLayoutParams()) != null) {
                    layoutParams2.width = -2;
                }
                View view = (View) this.LIZLLL.getValue();
                if (view != null) {
                    view.setVisibility(8);
                }
                View view2 = (View) this.LIZLLL.getValue();
                if (view2 != null) {
                    View view3 = (View) this.LIZLLL.getValue();
                    if (view3 != null) {
                        layoutParams = view3.getLayoutParams();
                    } else {
                        layoutParams = null;
                    }
                    if ((layoutParams instanceof ViewGroup.MarginLayoutParams) && (marginLayoutParams = (ViewGroup.MarginLayoutParams) layoutParams) != null) {
                        marginLayoutParams.setMarginStart(0);
                        marginLayoutParams2 = marginLayoutParams;
                    }
                    GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ViewInflateLancet_setLayoutParams(view2, marginLayoutParams2);
                }
            }

            /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
            {
                super(itemView);
                Intrinsics.checkNotNullParameter(itemView, "itemView");
                this.LIZLLL = LazyKt__LazyJVMKt.lazy(new ALambdaS857S0100000_26((View) itemView, 880));
            }

            @Override // X.AbstractC1189430gws
            public final boolean LJI(Word word) {
                String tagType;
                CommentExtraInfo extraInfo;
                Intrinsics.checkNotNullParameter(word, "word");
                Params params = word.getParams();
                if (params != null && (extraInfo = params.getExtraInfo()) != null) {
                    tagType = extraInfo.getTagType();
                } else {
                    tagType = null;
                }
                if (Intrinsics.areEqual(tagType, "icon")) {
                    return super.LJI(word);
                }
                return false;
            }

            /* JADX WARN: Removed duplicated region for block: B:48:0x00bb  */
            @Override // X.AbstractC1189430gws
            /*
                Code decompiled incorrectly, please refer to instructions dump.
                To view partially-correct add '--show-bad-code' argument
            */
            public final float LIZLLL(com.ss.android.ugc.aweme.discover.model.suggest.Word r13) throws java.lang.NumberFormatException {
                /*
                    r12 = this;
                    java.lang.String r8 = "1"
                    java.lang.String r7 = "java/lang/Exception"
                    java.lang.String r6 = "glabwid1"
                    java.lang.String r5 = "c.s.a.u.aw.sea.ent.p.sea.sea1.lab.sta11"
                    java.lang.String r0 = "word"
                    kotlin.jvm.internal.Intrinsics.checkNotNullParameter(r13, r0)
                    com.ss.android.ugc.aweme.discover.model.suggest.Params r0 = r13.getParams()
                    if (r0 == 0) goto L2c
                    com.ss.android.ugc.aweme.discover.model.suggest.CommentExtraInfo r0 = r0.getExtraInfo()
                    if (r0 == 0) goto L2c
                    int r0 = r0.getIconOffset()
                    float r11 = X.C085A.LIZIZ(r0)
                L21:
                    kotlin.Lazy r0 = r12.LIZLLL
                    java.lang.Object r2 = r0.getValue()
                    android.widget.TextView r2 = (android.widget.TextView) r2
                    if (r2 != 0) goto L2e
                    return r11
                L2c:
                    r11 = 0
                    goto L21
                L2e:
                    r9 = 0
                    r4 = 0
                    com.ss.android.ugc.aweme.discover.model.suggest.Params r0 = r13.getParams()     // Catch: java.lang.Exception -> L47
                    if (r0 == 0) goto L45
                    com.ss.android.ugc.aweme.discover.model.suggest.CommentExtraInfo r0 = r0.getExtraInfo()     // Catch: java.lang.Exception -> L47
                    if (r0 == 0) goto L45
                    java.lang.String r0 = r0.getIconHeight()     // Catch: java.lang.Exception -> L47
                L40:
                    int r3 = java.lang.Integer.parseInt(r0)     // Catch: java.lang.Exception -> L47
                    goto L4c
                L45:
                    r0 = r4
                    goto L40
                L47:
                    r0 = move-exception
                    com.bytedance.qss.common.catcher.CatcherTrace.reportThrowable(r0, r5, r6, r7, r8)
                    r3 = 0
                L4c:
                    com.ss.android.ugc.aweme.discover.model.suggest.Params r0 = r13.getParams()     // Catch: java.lang.Exception -> L63
                    if (r0 == 0) goto L61
                    com.ss.android.ugc.aweme.discover.model.suggest.CommentExtraInfo r0 = r0.getExtraInfo()     // Catch: java.lang.Exception -> L63
                    if (r0 == 0) goto L61
                    java.lang.String r0 = r0.getIconWidth()     // Catch: java.lang.Exception -> L63
                L5c:
                    int r1 = java.lang.Integer.parseInt(r0)     // Catch: java.lang.Exception -> L63
                    goto L68
                L61:
                    r0 = r4
                    goto L5c
                L63:
                    r0 = move-exception
                    com.bytedance.qss.common.catcher.CatcherTrace.reportThrowable(r0, r5, r6, r7, r8)
                    r1 = 0
                L68:
                    float r0 = X.C085A.LIZIZ(r3)
                    int r0 = (int) r0
                    float r0 = (float) r0
                    r10 = 1065353216(0x3f800000, float:1.0)
                    float r10 = r10 * r0
                    float r10 = r10 / r0
                    float r0 = X.C085A.LIZIZ(r1)
                    int r0 = (int) r0
                    float r0 = (float) r0
                    float r10 = r10 * r0
                    float r0 = r12.LIZJ(r13)
                    float r10 = r10 + r0
                    com.ss.android.ugc.aweme.discover.model.suggest.Params r0 = r13.getParams()
                    if (r0 == 0) goto L95
                    com.ss.android.ugc.aweme.discover.model.suggest.CommentExtraInfo r0 = r0.getExtraInfo()
                    if (r0 == 0) goto L95
                    java.lang.String r3 = r0.getIconText()
                L8e:
                    boolean r0 = android.text.TextUtils.isEmpty(r3)
                    if (r0 != 0) goto Lbb
                    goto L97
                L95:
                    r3 = r4
                    goto L8e
                L97:
                    com.google.gson.Gson r1 = r12.LIZIZ()     // Catch: java.lang.Exception -> Lb4
                    java.lang.Class<com.ss.android.ugc.aweme.discover.model.suggest.IconTextSegment> r0 = com.ss.android.ugc.aweme.discover.model.suggest.IconTextSegment.class
                    java.lang.Object r0 = r1.fromJson(r3, r0)     // Catch: java.lang.Exception -> Lb4
                    com.ss.android.ugc.aweme.discover.model.suggest.IconTextSegment r0 = (com.ss.android.ugc.aweme.discover.model.suggest.IconTextSegment) r0     // Catch: java.lang.Exception -> Lb4
                    if (r0 == 0) goto Lbb
                    java.util.List r0 = r0.getSegments()     // Catch: java.lang.Exception -> Lb4
                    if (r0 == 0) goto Lbb
                    java.lang.Object r1 = kotlin.collections.CollectionsKt.getOrNull(r0, r9)     // Catch: java.lang.Exception -> Lb4
                    com.ss.android.ugc.aweme.discover.model.suggest.IconText r1 = (com.ss.android.ugc.aweme.discover.model.suggest.IconText) r1     // Catch: java.lang.Exception -> Lb4
                    if (r1 == 0) goto Lbc
                    goto Lbe
                Lb4:
                    r0 = move-exception
                    com.bytedance.qss.common.catcher.CatcherTrace.reportThrowable(r0, r5, r6, r7, r8)
                    com.GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ThrowableLancet_thrPrintStackTrace(r0)
                Lbb:
                    r1 = r4
                Lbc:
                    r0 = r4
                    goto Lc2
                Lbe:
                    java.lang.String r0 = r1.getWords()
                Lc2:
                    boolean r0 = android.text.TextUtils.isEmpty(r0)
                    if (r0 != 0) goto Ld7
                    android.text.TextPaint r0 = r2.getPaint()
                    if (r1 == 0) goto Ld2
                    java.lang.String r4 = r1.getWords()
                Ld2:
                    float r0 = r0.measureText(r4)
                    float r10 = r10 + r0
                Ld7:
                    int r0 = X.C1189480gwx.LIZIZ(r2)
                    float r1 = (float) r0
                    int r0 = X.C1189480gwx.LIZ(r2)
                    float r0 = (float) r0
                    float r1 = r1 + r0
                    float r1 = r1 + r11
                    float r1 = r1 + r10
                    return r1
                */
                throw new UnsupportedOperationException("Method not decompiled: X.C1189440gwt.LIZLLL(com.ss.android.ugc.aweme.discover.model.suggest.Word):float");
            }

            /* JADX WARN: Removed duplicated region for block: B:29:0x0072  */
            /* JADX WARN: Removed duplicated region for block: B:63:0x00de  */
            @Override // X.AbstractC1189430gws
            /*
                Code decompiled incorrectly, please refer to instructions dump.
                To view partially-correct add '--show-bad-code' argument
            */
            public final void LJII(com.ss.android.ugc.aweme.discover.model.suggest.Word r13) throws java.lang.NumberFormatException {
                /*
                    Method dump skipped, instructions count: 316
                    To view this dump add '--comments-level debug' option
                */
                throw new UnsupportedOperationException("Method not decompiled: X.C1189440gwt.LJII(com.ss.android.ugc.aweme.discover.model.suggest.Word):void");
            }
        });
        this.LIZJ = linkedHashSet;
    }
}

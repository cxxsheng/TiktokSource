package X;

import android.text.TextUtils;
import android.view.View;
import android.view.ViewGroup;
import android.widget.RelativeLayout;
import com.GlobalProxyLancet;
import com.bytedance.common.profilesdk.ProfileManager;
import com.bytedance.common.utility.UIUtils;
import com.bytedance.ies.dmt.ui.widget.DmtTextView;
import com.bytedance.qss.common.catcher.CatcherTrace;
import com.google.gson.Gson;
import com.ss.android.ugc.aweme.R;
import com.ss.android.ugc.aweme.discover.model.suggest.CommentExtraInfo;
import com.ss.android.ugc.aweme.discover.model.suggest.IconTextSegment;
import com.ss.android.ugc.aweme.discover.model.suggest.Params;
import com.ss.android.ugc.aweme.discover.model.suggest.Word;
import com.ss.android.ugc.aweme.search.entrance.poi.search.searchbar.PoiSearchBar;
import java.util.ArrayList;
import java.util.List;
import kotlin.Lazy;
import kotlin.LazyKt__LazyJVMKt;
import kotlin.jvm.internal.AFLambdaS324S0000000_26;
import kotlin.jvm.internal.ALambdaS857S0100000_26;
import kotlin.jvm.internal.Intrinsics;

/* renamed from: X.0gws, reason: invalid class name and case insensitive filesystem */
/* loaded from: classes20.dex */
public abstract class AbstractC1189430gws {
    public final View LIZ;
    public final Lazy LIZIZ;
    public final Lazy LIZJ;

    public abstract float LIZLLL(Word word);

    public final RelativeLayout LIZ() {
        return (RelativeLayout) this.LIZJ.getValue();
    }

    public final Gson LIZIZ() {
        return (Gson) this.LIZIZ.getValue();
    }

    public void LJFF() {
        ViewGroup.LayoutParams layoutParams;
        ViewGroup.MarginLayoutParams marginLayoutParams;
        RelativeLayout relativeLayoutLIZ = LIZ();
        if (relativeLayoutLIZ != null) {
            relativeLayoutLIZ.setVisibility(8);
        }
        RelativeLayout relativeLayoutLIZ2 = LIZ();
        if (relativeLayoutLIZ2 != null) {
            relativeLayoutLIZ2.setPadding(0, 0, 0, 0);
        }
        RelativeLayout relativeLayoutLIZ3 = LIZ();
        if (relativeLayoutLIZ3 != null) {
            RelativeLayout relativeLayoutLIZ4 = LIZ();
            ViewGroup.MarginLayoutParams marginLayoutParams2 = null;
            if (relativeLayoutLIZ4 != null) {
                layoutParams = relativeLayoutLIZ4.getLayoutParams();
            } else {
                layoutParams = null;
            }
            if ((layoutParams instanceof ViewGroup.MarginLayoutParams) && (marginLayoutParams = (ViewGroup.MarginLayoutParams) layoutParams) != null) {
                marginLayoutParams.setMarginStart(0);
                marginLayoutParams.setMarginEnd(0);
                marginLayoutParams2 = marginLayoutParams;
            }
            GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ViewInflateLancet_setLayoutParams(relativeLayoutLIZ3, marginLayoutParams2);
        }
    }

    public static int LJ(View view) {
        return view.getWidth() + C1189480gwx.LIZ(view) + C1189480gwx.LIZIZ(view);
    }

    public AbstractC1189430gws(PoiSearchBar itemView) {
        Intrinsics.checkNotNullParameter(itemView, "itemView");
        this.LIZ = itemView;
        this.LIZIZ = LazyKt__LazyJVMKt.lazy(AFLambdaS324S0000000_26.get$arr$(746));
        this.LIZJ = LazyKt__LazyJVMKt.lazy(new ALambdaS857S0100000_26(this, 877));
    }

    /* JADX WARN: Removed duplicated region for block: B:29:0x0076 A[Catch: Exception -> 0x00b0, TryCatch #0 {Exception -> 0x00b0, blocks: (B:27:0x0070, B:30:0x007b, B:32:0x0081, B:33:0x0097, B:35:0x009d, B:36:0x00a1, B:38:0x00a9, B:29:0x0076), top: B:48:0x0070 }] */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct add '--show-bad-code' argument
    */
    public final float LIZJ(com.ss.android.ugc.aweme.discover.model.suggest.Word r9) {
        /*
            r8 = this;
            java.lang.String r0 = "word"
            kotlin.jvm.internal.Intrinsics.checkNotNullParameter(r9, r0)
            r7 = 0
            com.ss.android.ugc.aweme.discover.model.suggest.Params r0 = r9.getParams()     // Catch: java.lang.Exception -> Lb7
            if (r0 == 0) goto Lb6
            com.ss.android.ugc.aweme.discover.model.suggest.CommentExtraInfo r0 = r0.getExtraInfo()     // Catch: java.lang.Exception -> Lb7
            if (r0 == 0) goto Lb6
            java.lang.String r2 = r0.getIconText()     // Catch: java.lang.Exception -> Lb7
            if (r2 == 0) goto Lb6
            com.google.gson.Gson r1 = r8.LIZIZ()     // Catch: java.lang.Exception -> Lb7
            java.lang.Class<com.ss.android.ugc.aweme.discover.model.suggest.IconTextSegment> r0 = com.ss.android.ugc.aweme.discover.model.suggest.IconTextSegment.class
            java.lang.Object r6 = r1.fromJson(r2, r0)     // Catch: java.lang.Exception -> Lb7
            com.ss.android.ugc.aweme.discover.model.suggest.IconTextSegment r6 = (com.ss.android.ugc.aweme.discover.model.suggest.IconTextSegment) r6     // Catch: java.lang.Exception -> Lb7
            if (r6 == 0) goto L2c
            java.util.List r2 = r6.getLabelMargin()     // Catch: java.lang.Exception -> Lb7
            if (r2 != 0) goto L31
        L2c:
            java.util.ArrayList r2 = new java.util.ArrayList     // Catch: java.lang.Exception -> Lb7
            r2.<init>()     // Catch: java.lang.Exception -> Lb7
        L31:
            int r0 = r2.size()     // Catch: java.lang.Exception -> Lb7
            r4 = 1
            r5 = 4
            r1 = 0
            if (r0 < r5) goto L51
            java.lang.Object r0 = r2.get(r1)     // Catch: java.lang.Exception -> Lb7
            java.lang.Number r0 = (java.lang.Number) r0     // Catch: java.lang.Exception -> Lb7
            float r3 = r0.floatValue()     // Catch: java.lang.Exception -> Lb7
            java.lang.Object r0 = r2.get(r4)     // Catch: java.lang.Exception -> Lb7
            java.lang.Number r0 = (java.lang.Number) r0     // Catch: java.lang.Exception -> Lb7
            float r0 = r0.floatValue()     // Catch: java.lang.Exception -> Lb7
            float r3 = r3 + r7
            float r3 = r3 + r0
            goto L6e
        L51:
            android.widget.RelativeLayout r0 = r8.LIZ()     // Catch: java.lang.Exception -> Lb7
            if (r0 == 0) goto L68
            int r0 = X.C1189480gwx.LIZIZ(r0)     // Catch: java.lang.Exception -> Lb7
        L5b:
            float r0 = (float) r0     // Catch: java.lang.Exception -> Lb7
            float r7 = r7 + r0
            android.widget.RelativeLayout r0 = r8.LIZ()     // Catch: java.lang.Exception -> Lb7
            if (r0 == 0) goto L6a
            int r0 = X.C1189480gwx.LIZ(r0)     // Catch: java.lang.Exception -> Lb7
            goto L6b
        L68:
            r0 = 0
            goto L5b
        L6a:
            r0 = 0
        L6b:
            float r0 = (float) r0     // Catch: java.lang.Exception -> Lb7
            float r3 = r7 + r0
        L6e:
            if (r6 == 0) goto L76
            java.util.List r2 = r6.getLabelPadding()     // Catch: java.lang.Exception -> Lb0
            if (r2 != 0) goto L7b
        L76:
            java.util.ArrayList r2 = new java.util.ArrayList     // Catch: java.lang.Exception -> Lb0
            r2.<init>()     // Catch: java.lang.Exception -> Lb0
        L7b:
            int r0 = r2.size()     // Catch: java.lang.Exception -> Lb0
            if (r0 < r5) goto L97
            java.lang.Object r0 = r2.get(r1)     // Catch: java.lang.Exception -> Lb0
            java.lang.Number r0 = (java.lang.Number) r0     // Catch: java.lang.Exception -> Lb0
            float r1 = r0.floatValue()     // Catch: java.lang.Exception -> Lb0
            java.lang.Object r0 = r2.get(r4)     // Catch: java.lang.Exception -> Lb0
            java.lang.Number r0 = (java.lang.Number) r0     // Catch: java.lang.Exception -> Lb0
            float r0 = r0.floatValue()     // Catch: java.lang.Exception -> Lb0
            float r3 = r3 + r1
            goto Lb4
        L97:
            android.widget.RelativeLayout r0 = r8.LIZ()     // Catch: java.lang.Exception -> Lb0
            if (r0 == 0) goto Lae
            int r0 = r0.getPaddingStart()     // Catch: java.lang.Exception -> Lb0
        La1:
            float r0 = (float) r0     // Catch: java.lang.Exception -> Lb0
            float r3 = r3 + r0
            android.widget.RelativeLayout r0 = r8.LIZ()     // Catch: java.lang.Exception -> Lb0
            if (r0 == 0) goto Lb3
            int r1 = r0.getPaddingEnd()     // Catch: java.lang.Exception -> Lb0
            goto Lb3
        Lae:
            r0 = 0
            goto La1
        Lb0:
            r4 = move-exception
            r7 = r3
            goto Lb8
        Lb3:
            float r0 = (float) r1
        Lb4:
            float r7 = r3 + r0
        Lb6:
            return r7
        Lb7:
            r4 = move-exception
        Lb8:
            java.lang.String r3 = "c.s.a.u.aw.sea.ent.p.sea.sea1.lab.bas60"
            java.lang.String r2 = "glabmar2andpad2"
            java.lang.String r1 = "java/lang/Exception"
            java.lang.String r0 = "1"
            com.bytedance.qss.common.catcher.CatcherTrace.reportThrowable(r4, r3, r2, r1, r0)
            return r7
        */
        throw new UnsupportedOperationException("Method not decompiled: X.AbstractC1189430gws.LIZJ(com.ss.android.ugc.aweme.discover.model.suggest.Word):float");
    }

    public boolean LJI(Word word) {
        Intrinsics.checkNotNullParameter(word, "word");
        if (word.getWordType() == 0) {
            return false;
        }
        DmtTextView dmtTextView = (DmtTextView) GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById(this.LIZ, R.id.et_search_kw);
        float fMeasureText = dmtTextView.getPaint().measureText(dmtTextView.getText().toString()) + dmtTextView.getPaddingStart();
        Intrinsics.checkNotNull(dmtTextView);
        View viewCom_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById = GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById(this.LIZ, R.id.ka__res_0x7f0a4648);
        View viewCom_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById2 = GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById(this.LIZ, R.id.divider);
        View viewCom_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById3 = GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById(this.LIZ, R.id.bpb);
        Intrinsics.checkNotNull(GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById(this.LIZ, R.id.lnf));
        float fLJ = LJ(r0) + fMeasureText + C1189480gwx.LIZIZ(dmtTextView) + LIZLLL(word);
        Intrinsics.checkNotNull(viewCom_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById);
        Intrinsics.checkNotNull(viewCom_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById2);
        float fLJ2 = fLJ + LJ(viewCom_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById) + LJ(viewCom_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById2);
        Intrinsics.checkNotNull(viewCom_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById3);
        if (fLJ2 + LJ(viewCom_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById3) + UIUtils.px2dip(this.LIZ.getContext(), 1.0f) >= GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById(this.LIZ, R.id.fl_intput_hint_container).getWidth()) {
            return false;
        }
        return true;
    }

    public void LJII(Word word) {
        String iconText;
        IconTextSegment iconTextSegment;
        List<Float> labelPadding;
        List<Float> arrayList;
        ViewGroup.LayoutParams layoutParams;
        ViewGroup.MarginLayoutParams marginLayoutParams;
        CommentExtraInfo extraInfo;
        Intrinsics.checkNotNullParameter(word, "word");
        Params params = word.getParams();
        ViewGroup.MarginLayoutParams marginLayoutParams2 = null;
        if (params != null && (extraInfo = params.getExtraInfo()) != null) {
            iconText = extraInfo.getIconText();
        } else {
            iconText = null;
        }
        if (!TextUtils.isEmpty(iconText)) {
            try {
                iconTextSegment = (IconTextSegment) LIZIZ().fromJson(iconText, IconTextSegment.class);
            } catch (Exception e) {
                CatcherTrace.reportThrowable(e, "c.s.a.u.aw.sea.ent.p.sea.sea1.lab.bas60", "s", "java/lang/Exception", ProfileManager.VERSION);
                GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ThrowableLancet_thrPrintStackTrace(e);
            }
            if (iconTextSegment == null || (labelPadding = iconTextSegment.getLabelPadding()) == null) {
                labelPadding = new ArrayList<>();
            }
        } else {
            iconTextSegment = null;
            labelPadding = new ArrayList<>();
        }
        if (labelPadding.size() >= 4) {
            float fFloatValue = labelPadding.get(0).floatValue();
            float fFloatValue2 = labelPadding.get(1).floatValue();
            float fFloatValue3 = labelPadding.get(2).floatValue();
            float fFloatValue4 = labelPadding.get(3).floatValue();
            RelativeLayout relativeLayoutLIZ = LIZ();
            if (relativeLayoutLIZ != null) {
                relativeLayoutLIZ.setPadding((int) C085A.LIZ(fFloatValue), (int) C085A.LIZ(fFloatValue3), (int) C085A.LIZ(fFloatValue2), (int) C085A.LIZ(fFloatValue4));
            }
        }
        if (iconTextSegment == null || (arrayList = iconTextSegment.getLabelMargin()) == null) {
            arrayList = new ArrayList<>();
        }
        if (arrayList.size() >= 4) {
            float fFloatValue5 = arrayList.get(0).floatValue();
            float fFloatValue6 = arrayList.get(1).floatValue();
            RelativeLayout relativeLayoutLIZ2 = LIZ();
            if (relativeLayoutLIZ2 != null) {
                RelativeLayout relativeLayoutLIZ3 = LIZ();
                if (relativeLayoutLIZ3 != null) {
                    layoutParams = relativeLayoutLIZ3.getLayoutParams();
                } else {
                    layoutParams = null;
                }
                if ((layoutParams instanceof ViewGroup.MarginLayoutParams) && (marginLayoutParams = (ViewGroup.MarginLayoutParams) layoutParams) != null) {
                    marginLayoutParams.setMarginStart((int) C085A.LIZ(fFloatValue5));
                    marginLayoutParams.setMarginEnd((int) C085A.LIZ(fFloatValue6));
                    marginLayoutParams2 = marginLayoutParams;
                }
                GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ViewInflateLancet_setLayoutParams(relativeLayoutLIZ2, marginLayoutParams2);
            }
        }
    }
}

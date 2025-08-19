package X;

import android.content.Context;
import android.content.DialogInterface;
import android.text.TextUtils;
import android.view.View;
import android.view.ViewGroup;
import android.view.ViewStub;
import android.widget.FrameLayout;
import android.widget.TextView;
import com.GlobalProxyLancet;
import com.bytedance.dux.dialog.alert.ButtonStyleController;
import com.bytedance.dux.dialog.alert.DuxAlertDialog;
import com.bytedance.dux.dialog.alert.DuxAlertDialogBuilder;
import com.bytedance.dux.dialog.alert.StyleController;
import com.common.utils.UExKt;
import com.ss.android.ugc.aweme.R;
import com.ss.android.ugc.aweme.im.sdk.utils.ImResUtilKt;
import com.ss.android.ugc.aweme.widget.flowlayout.TagFlowLayout;
import com.ss.android.ugc.exview.ExViewStub;
import java.util.List;
import kotlin.TuplesKt;
import kotlin.collections.MapsKt__MapsJVMKt;
import kotlin.jvm.internal.Intrinsics;

/* renamed from: X.1636, reason: invalid class name */
/* loaded from: classes38.dex */
public final class AnonymousClass1636 extends ExViewStub {
    public TagFlowLayout a;

    @Override // com.ss.android.ugc.exview.ExViewStub
    public final int layoutDesc() {
        return R.layout.__res_0x7f0d17d3;
    }

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public AnonymousClass1636(ViewStub viewStub) {
        super(viewStub);
        Intrinsics.checkNotNullParameter(viewStub, "viewStub");
    }

    @Override // com.ss.android.ugc.exview.ExViewStub
    public final void init(View parentView) {
        Intrinsics.checkNotNullParameter(parentView, "parentView");
        this.a = (TagFlowLayout) GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById(parentView, R.id.zy1);
    }

    public final void LIZJ(final List<AnonymousClass1639> list) {
        if (list != null && !list.isEmpty()) {
            setVisibility(0);
            Integer numLJII = list.get(0).LJII();
            if (numLJII != null && numLJII.intValue() == 2) {
                TagFlowLayout tagFlowLayout = this.a;
                if (tagFlowLayout != null) {
                    tagFlowLayout.g = UExKt.LIZIZ(16);
                }
            } else {
                TagFlowLayout tagFlowLayout2 = this.a;
                if (tagFlowLayout2 != null) {
                    tagFlowLayout2.g = UExKt.LIZIZ(4);
                }
            }
            TagFlowLayout tagFlowLayout3 = this.a;
            if (tagFlowLayout3 != null) {
                tagFlowLayout3.setAdapter(new C0O6E<AnonymousClass1639>(list) { // from class: X.1638
                    /* JADX WARN: Removed duplicated region for block: B:52:0x0123  */
                    /* JADX WARN: Removed duplicated region for block: B:54:0x0126 A[Catch: Exception -> 0x01db, TryCatch #0 {Exception -> 0x01db, blocks: (B:46:0x0109, B:49:0x0117, B:54:0x0126, B:58:0x0132, B:59:0x0136, B:62:0x0142, B:67:0x0151, B:73:0x015e, B:78:0x0169, B:80:0x016d, B:81:0x0171, B:83:0x0181, B:64:0x0149, B:51:0x011e), top: B:106:0x0109 }] */
                    /* JADX WARN: Removed duplicated region for block: B:56:0x012f  */
                    /* JADX WARN: Removed duplicated region for block: B:57:0x0130  */
                    /* JADX WARN: Removed duplicated region for block: B:61:0x0140  */
                    /* JADX WARN: Removed duplicated region for block: B:63:0x0147  */
                    /* JADX WARN: Removed duplicated region for block: B:65:0x014e  */
                    /* JADX WARN: Removed duplicated region for block: B:70:0x0159  */
                    /* JADX WARN: Removed duplicated region for block: B:72:0x015c  */
                    /* JADX WARN: Removed duplicated region for block: B:94:0x01ca  */
                    @Override // X.C0O6E
                    /*
                        Code decompiled incorrectly, please refer to instructions dump.
                        To view partially-correct add '--show-bad-code' argument
                    */
                    public final android.view.View LIZ(com.ss.android.ugc.aweme.widget.flowlayout.FlowLayout r20, int r21, X.AnonymousClass1639 r22) throws java.lang.Throwable {
                        /*
                            Method dump skipped, instructions count: 488
                            To view this dump add '--comments-level debug' option
                        */
                        throw new UnsupportedOperationException("Method not decompiled: X.AnonymousClass1638.LIZ(com.ss.android.ugc.aweme.widget.flowlayout.FlowLayout, int, java.lang.Object):android.view.View");
                    }
                });
            }
            TagFlowLayout tagFlowLayout4 = this.a;
            if (tagFlowLayout4 != null) {
                tagFlowLayout4.setOnTagClickListener(new C0O6G() { // from class: X.1637
                    @Override // X.C0O6G
                    public final void LIZ(int i, TagFlowLayout tagFlowLayout5) {
                        String string;
                        AnonymousClass1639 anonymousClass1639 = list.get(i);
                        Integer numLJIIIZ = anonymousClass1639.LJIIIZ();
                        String string2 = null;
                        if (numLJIIIZ != null) {
                            string = numLJIIIZ.toString();
                        } else {
                            string = null;
                        }
                        C1866710yZG.LJFF("C_qualified_label_click", MapsKt__MapsJVMKt.mapOf(TuplesKt.to("label_tag_type", string)));
                        if (TextUtils.isEmpty(anonymousClass1639.LJI())) {
                            if (anonymousClass1639.LJIIIIZZ() != null) {
                                Integer numLJIIIZ2 = anonymousClass1639.LJIIIZ();
                                if (numLJIIIZ2 != null) {
                                    string2 = numLJIIIZ2.toString();
                                }
                                C1866710yZG.LJFF("C_qualified_label_dialog_show", MapsKt__MapsJVMKt.mapOf(TuplesKt.to("label_tag_type", string2)));
                                AnonymousClass1636 anonymousClass1636 = this;
                                Context context = tagFlowLayout5.getContext();
                                Intrinsics.checkNotNullExpressionValue(context, "getContext(...)");
                                final C163A c163aLJIIIIZZ = anonymousClass1639.LJIIIIZZ();
                                anonymousClass1636.getClass();
                                if (c163aLJIIIIZZ != null) {
                                    DuxAlertDialogBuilder duxAlertDialogBuilder = new DuxAlertDialogBuilder(context);
                                    duxAlertDialogBuilder.title(c163aLJIIIIZZ.LIZLLL());
                                    duxAlertDialogBuilder.message(c163aLJIIIIZZ.LIZIZ());
                                    String strLIZ = c163aLJIIIIZZ.LIZ();
                                    if (strLIZ == null) {
                                        strLIZ = "";
                                    }
                                    DuxAlertDialogBuilder.positiveButton$default(duxAlertDialogBuilder, strLIZ, new DialogInterface.OnClickListener() { // from class: X.0mn7
                                        @Override // android.content.DialogInterface.OnClickListener
                                        public final void onClick(DialogInterface dialog, int i2) {
                                            Intrinsics.checkNotNullParameter(dialog, "dialog");
                                            dialog.dismiss();
                                        }
                                    }, (ButtonStyleController.TextColorType) null, 4, (Object) null);
                                    duxAlertDialogBuilder.body(new StyleController() { // from class: X.0FSo
                                        @Override // com.bytedance.dux.dialog.alert.StyleController
                                        public final void attachToDialog(DuxAlertDialog dialog) {
                                            Intrinsics.checkNotNullParameter(dialog, "dialog");
                                        }

                                        @Override // com.bytedance.dux.dialog.alert.StyleController
                                        public final void attachToParent(Context context2, FrameLayout parent) {
                                            Intrinsics.checkNotNullParameter(context2, "context");
                                            Intrinsics.checkNotNullParameter(parent, "parent");
                                            if (!TextUtils.isEmpty(c163aLJIIIIZZ.LIZJ())) {
                                                TextView textView = new TextView(context2);
                                                textView.setText(c163aLJIIIIZZ.LIZJ());
                                                textView.setTextSize(2, 14.0f);
                                                textView.setTextColor(ImResUtilKt.getColor(R.color.__res_0x7f060192));
                                                textView.setGravity(1);
                                                parent.addView(textView, new ViewGroup.LayoutParams(-1, -1));
                                            }
                                        }
                                    });
                                    GlobalProxyLancet.com_ss_android_ugc_aweme_teen_host_lancet_DialogLancet_show_com_ss_android_ugc_aweme_lancet_view_OperateLancet_dialogShow_com_ss_android_ugc_aweme_lancet_dialogandpopup_GlobalGrayLancet_show_com_ss_android_ugc_aweme_lancet_dialog_GlobalDialogLancet_show_com_bytedance_timon_scenecontext_lancet_SceneContextLancet$DialogShowLancet_show_com_bytedance_scalpel_scenemanager_lancet_common_DialogLancet_show(duxAlertDialogBuilder.build());
                                    return;
                                }
                                return;
                            }
                            return;
                        }
                        C1726060uuP.LIZJ(anonymousClass1639.LJI(), "service_tag", "smart_router");
                    }
                });
                return;
            }
            return;
        }
        setVisibility(8);
    }
}

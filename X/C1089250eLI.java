package X;

import Y.ACListenerS16S0200000_2;
import android.app.Activity;
import android.util.TypedValue;
import android.view.LayoutInflater;
import android.view.View;
import android.view.ViewGroup;
import android.widget.ImageView;
import android.widget.TextView;
import com.GlobalProxyLancet;
import com.bytedance.dux.popover.DuxPopover;
import com.bytedance.ies.ugc.appcontext.AppMonitor;
import com.bytedance.qmi.handler.base.QmiHandler;
import com.ss.android.ugc.aweme.R;
import com.ss.android.ugc.aweme.comment.ui.longpress.CommentLongPressShareModel;
import com.ss.android.ugc.aweme.kiwi.model.QModel;
import com.ss.android.ugc.aweme.lego.experiment.PageSessionHandleDelay;
import com.ss.android.ugc.bytex.async.stack.TransmitHandler;
import com.ss.android.ugc.bytex.async.stack.broken_chain.CallbackRunnable;
import java.util.LinkedHashMap;
import kotlin.jvm.internal.Intrinsics;
import kotlin.math.MathKt__MathJVMKt;

/* renamed from: X.0eLI, reason: invalid class name and case insensitive filesystem */
/* loaded from: classes18.dex */
public final class C1089250eLI extends AbstractC1066610dkm {
    public int c;

    @Override // X.AbstractC1066610dkm, com.ss.android.ugc.aweme.kiwi.presenter.QPresenter
    public final void onBind(QModel qModel) throws Throwable {
        if (!(qModel instanceof C1069070dok)) {
            return;
        }
        C1069070dok c1069070dok = (C1069070dok) qModel;
        QModel qModel2 = (QModel) ((LinkedHashMap) c1069070dok.j).get(this);
        if (!(qModel2 instanceof CommentLongPressShareModel)) {
            return;
        }
        d0(c1069070dok);
        AbstractC1069140dor abstractC1069140dor = (AbstractC1069140dor) qModel2;
        c0(abstractC1069140dor);
        LayoutInflater layoutInflaterFrom = LayoutInflater.from(getView().getContext());
        View view = getView();
        Intrinsics.checkNotNull(view, "null cannot be cast to non-null type android.view.ViewGroup");
        GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ViewInflateLancet_inflate(layoutInflaterFrom, R.layout.__res_0x7f0d0494, (ViewGroup) view, true);
        if (abstractC1069140dor instanceof CommentLongPressShareModel) {
            TextView textView = (TextView) GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById(getView(), R.id.x0__res_0x7f0a9cc2);
            if (textView != null) {
                textView.setText(((CommentLongPressShareModel) abstractC1069140dor).LJIIZILJ());
            } else {
                textView = null;
            }
            ImageView imageView = (ImageView) GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById(getView(), R.id.x05);
            if (imageView != null) {
                imageView.setImageResource(((CommentLongPressShareModel) abstractC1069140dor).LJIILLIIL());
            }
            View viewCom_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById = GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById(getView(), R.id.content_layout);
            if (!abstractC1069140dor.LJI()) {
                viewCom_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById.setVisibility(8);
            } else {
                if (viewCom_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById != null) {
                }
                e0((CommentLongPressShareModel) abstractC1069140dor, textView);
            }
            GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_jarvis_UserActionLancet_setOnClickListener_com_ss_android_ugc_aweme_lancet_ViewClickLancet_setOnClickListener_com_ss_android_ugc_aweme_lancet_BstHook_setOnClickListener_com_ss_android_ugc_aweme_lancet_AdViewClickLancet_setOnClickListener_com_bytedance_timon_scenecontext_lancet_SceneContextLancet$ViewLancet_setOnClickListener(viewCom_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById, new ACListenerS16S0200000_2(abstractC1069140dor, c1069070dok, 380));
            e0((CommentLongPressShareModel) abstractC1069140dor, textView);
        }
    }

    public final void e0(final CommentLongPressShareModel commentLongPressShareModel, final View view) {
        if (commentLongPressShareModel.LJIILL() && view != null) {
            if (this.c < 3 && view.getWindowToken() == null) {
                TransmitHandler transmitHandler = new TransmitHandler();
                QmiHandler.setName2(transmitHandler, "CommentLongShareItemPresenter_showGuidePopup");
                transmitHandler.postDelayed(new Runnable() { // from class: X.0eLJ
                    public CallbackRunnable _d_p;

                    @Override // java.lang.Runnable
                    public final void run() {
                        this.a.e0(commentLongPressShareModel, view);
                        this.a.c++;
                    }
                }, 200L);
            } else {
                this.c = 0;
                TransmitHandler transmitHandler2 = new TransmitHandler();
                QmiHandler.setName2(transmitHandler2, "CommentLongShareItemPresenter_showGuidePopup");
                transmitHandler2.postDelayed(new Runnable() { // from class: X.0WuC
                    public CallbackRunnable _d_p;

                    @Override // java.lang.Runnable
                    public final void run() {
                        Activity currentActivity = AppMonitor.INSTANCE.getCurrentActivity();
                        if (currentActivity != null) {
                            CommentLongPressShareModel commentLongPressShareModel2 = commentLongPressShareModel;
                            View view2 = view;
                            DuxPopover.Builder builder = new DuxPopover.Builder(currentActivity);
                            builder.setUseDefaultView(true);
                            builder.setNeedArrow(true);
                            commentLongPressShareModel2.getClass();
                            builder.setBubbleText("");
                            builder.setBgColor(C1044620dBJ.LJJJJLL(R.color.__res_0x7f0603d9));
                            builder.setYOffset(-MathKt__MathJVMKt.roundToInt(TypedValue.applyDimension(1, 30, GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ResourcesLancet_getSystem().getDisplayMetrics())));
                            builder.setXOffset(MathKt__MathJVMKt.roundToInt(TypedValue.applyDimension(1, 10, GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ResourcesLancet_getSystem().getDisplayMetrics())));
                            builder.setAutoDismissDelayMillis(PageSessionHandleDelay.DEFAULT);
                            builder.build().show(view2, 80, false);
                            commentLongPressShareModel2.LJIJI();
                        }
                    }
                }, 200L);
            }
        }
    }
}

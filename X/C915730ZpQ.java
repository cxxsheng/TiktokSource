package X;

import android.content.Context;
import android.graphics.Bitmap;
import android.os.Bundle;
import android.text.Layout;
import android.text.SpannableStringBuilder;
import android.view.LayoutInflater;
import android.view.MotionEvent;
import android.view.View;
import android.widget.TextView;
import com.GlobalProxyLancet;
import com.bytedance.android.livesdkapi.depend.model.live.EmojiDetail;
import com.bytedance.android.livesdkapi.depend.model.live.PreviewPromotion;
import com.bytedance.android.livesdkapi.service.ILiveService;
import com.bytedance.android.replay.ReplayContext;
import com.bytedance.common.profilesdk.ProfileManager;
import com.bytedance.dux.text.DuxTextView;
import com.bytedance.ies.ugc.appcontext.ApplicationHolder;
import com.bytedance.livesdk.preview.viewmodel.VHPreviewContext;
import com.bytedance.qss.common.catcher.CatcherTrace;
import com.bytedance.ugc.glue.monitor.UGCMonitor;
import com.ss.android.ugc.aweme.R;
import com.ss.android.ugc.aweme.base.ui.RemoteImageView;
import com.ss.android.ugc.aweme.feed.model.Aweme;
import com.ss.android.ugc.aweme.feed.widget.bottomguide.BottomGuideWidget;
import com.ss.android.ugc.aweme.juggle.log.OperateMonitor;
import com.ss.android.ugc.aweme.preinstall.PreinstallUtils;
import com.ss.android.ugc.bytex.async.stack.broken_chain.CallbackRunnable;
import com.ss.android.ugc.route_monitor.impl.ViewEventTracker;
import defpackage.v2;
import java.util.LinkedHashMap;
import java.util.List;
import java.util.Map;
import kotlin.TuplesKt;
import kotlin.collections.MapsKt__MapsKt;
import kotlin.jvm.internal.Intrinsics;
import t.TimonTransmit;

/* renamed from: X.0ZpQ, reason: invalid class name and case insensitive filesystem */
/* loaded from: classes16.dex */
public final class C915730ZpQ extends AbstractC915740ZpR {
    public final DuxTextView f;
    public final DuxTextView g;
    public final DuxTextView h;
    public final DuxTextView i;
    public final RemoteImageView j;
    public final RemoteImageView k;
    public final RemoteImageView l;

    /* renamed from: m, reason: collision with root package name */
    public final RemoteImageView f2689m;
    public final Map<Integer, Bitmap> n;
    public final Map<Integer, RemoteImageView> o;

    @Override // X.AbstractC915740ZpR
    public final void LIZIZ() {
    }

    @Override // X.AbstractC915740ZpR, android.view.View
    public final boolean onTouchEvent(MotionEvent motionEvent) {
        Boolean boolValueOf = Boolean.valueOf(super.onTouchEvent(motionEvent));
        if (boolValueOf != null) {
            boolean zBooleanValue = boolValueOf.booleanValue();
            try {
                if (ReplayContext.LJFF.LIZIZ && C0XNL.LIZLLL.LIZIZ()) {
                    v2.LIZJ(zBooleanValue, motionEvent, this);
                    return zBooleanValue;
                }
            } catch (Exception e) {
                CatcherTrace.reportThrowable(e, "c.s.a.u.aw.f.w.bottomguide.v.EmojiBottomGuideView", "com_ss_android_ugc_aweme_feed_widget_bottomguide_view_EmojiBottomGuideView_com_bytedance_android_replay_business_touch_TouchEventLancet_onTouchEvent", "java/lang/Exception", ProfileManager.VERSION);
            }
            return zBooleanValue;
        }
        throw new NullPointerException("null cannot be cast to non-null type kotlin.Boolean");
    }

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public C915730ZpQ(Context context) throws Throwable {
        DuxTextView duxTextView;
        DuxTextView duxTextView2;
        DuxTextView duxTextView3;
        DuxTextView duxTextView4;
        RemoteImageView remoteImageView;
        RemoteImageView remoteImageView2;
        RemoteImageView remoteImageView3;
        super(context);
        Intrinsics.checkNotNullParameter(context, "context");
        this.n = new LinkedHashMap();
        LinkedHashMap linkedHashMap = new LinkedHashMap();
        this.o = linkedHashMap;
        View viewCom_ss_android_ugc_aweme_lancet_ViewInflateLancet_inflate = GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ViewInflateLancet_inflate(LayoutInflater.from(context), R.layout.__res_0x7f0d21f3, this, true);
        if (viewCom_ss_android_ugc_aweme_lancet_ViewInflateLancet_inflate != null) {
            duxTextView = (DuxTextView) GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById(viewCom_ss_android_ugc_aweme_lancet_ViewInflateLancet_inflate, R.id.b7p);
        } else {
            duxTextView = null;
        }
        this.f = duxTextView;
        if (viewCom_ss_android_ugc_aweme_lancet_ViewInflateLancet_inflate != null) {
            duxTextView2 = (DuxTextView) GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById(viewCom_ss_android_ugc_aweme_lancet_ViewInflateLancet_inflate, R.id.b7q);
        } else {
            duxTextView2 = null;
        }
        this.g = duxTextView2;
        if (viewCom_ss_android_ugc_aweme_lancet_ViewInflateLancet_inflate != null) {
            duxTextView3 = (DuxTextView) GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById(viewCom_ss_android_ugc_aweme_lancet_ViewInflateLancet_inflate, R.id.b7r);
        } else {
            duxTextView3 = null;
        }
        this.h = duxTextView3;
        if (viewCom_ss_android_ugc_aweme_lancet_ViewInflateLancet_inflate != null) {
            duxTextView4 = (DuxTextView) GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById(viewCom_ss_android_ugc_aweme_lancet_ViewInflateLancet_inflate, R.id.b7s);
        } else {
            duxTextView4 = null;
        }
        this.i = duxTextView4;
        if (viewCom_ss_android_ugc_aweme_lancet_ViewInflateLancet_inflate != null) {
            remoteImageView = (RemoteImageView) GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById(viewCom_ss_android_ugc_aweme_lancet_ViewInflateLancet_inflate, R.id.b7l);
        } else {
            remoteImageView = null;
        }
        this.j = remoteImageView;
        if (viewCom_ss_android_ugc_aweme_lancet_ViewInflateLancet_inflate != null) {
            remoteImageView2 = (RemoteImageView) GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById(viewCom_ss_android_ugc_aweme_lancet_ViewInflateLancet_inflate, R.id.b7m);
        } else {
            remoteImageView2 = null;
        }
        this.k = remoteImageView2;
        if (viewCom_ss_android_ugc_aweme_lancet_ViewInflateLancet_inflate != null) {
            remoteImageView3 = (RemoteImageView) GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById(viewCom_ss_android_ugc_aweme_lancet_ViewInflateLancet_inflate, R.id.b7n);
        } else {
            remoteImageView3 = null;
        }
        this.l = remoteImageView3;
        RemoteImageView remoteImageView4 = viewCom_ss_android_ugc_aweme_lancet_ViewInflateLancet_inflate != null ? (RemoteImageView) GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById(viewCom_ss_android_ugc_aweme_lancet_ViewInflateLancet_inflate, R.id.b7o) : null;
        this.f2689m = remoteImageView4;
        linkedHashMap.put(0, remoteImageView);
        linkedHashMap.put(1, remoteImageView2);
        linkedHashMap.put(2, remoteImageView3);
        linkedHashMap.put(3, remoteImageView4);
    }

    @Override // X.AbstractC915740ZpR
    public final void LIZ(VHPreviewContext vHPreviewContext, Aweme aweme) {
        super.LIZ(vHPreviewContext, aweme);
        C915890Zpg.LJFF(this);
        LIZLLL(this.f, 0);
        LIZLLL(this.g, 1);
        LIZLLL(this.h, 2);
        LIZLLL(this.i, 3);
        LJ(this.j, 0);
        LJ(this.k, 1);
        LJ(this.l, 2);
        LJ(this.f2689m, 3);
    }

    public final void LJ(RemoteImageView remoteImageView, int i) {
        List<EmojiDetail> fastCommentEmoji;
        PreviewPromotion mPreviewPromotion = getMPreviewPromotion();
        if (mPreviewPromotion != null) {
            fastCommentEmoji = mPreviewPromotion.getFastCommentEmoji();
        } else {
            fastCommentEmoji = null;
        }
        int size = 0;
        if (remoteImageView != null) {
            remoteImageView.setVisibility(0);
        }
        if (fastCommentEmoji != null) {
            size = fastCommentEmoji.size();
        }
        if (i >= size && remoteImageView != null) {
            remoteImageView.setVisibility(8);
        }
    }

    public final void LIZLLL(final DuxTextView duxTextView, final int i) {
        final List<String> comments;
        PreviewPromotion mPreviewPromotion = getMPreviewPromotion();
        String emoji = null;
        if (mPreviewPromotion != null) {
            comments = mPreviewPromotion.getComments();
        } else {
            comments = null;
        }
        int size = 0;
        if (duxTextView != null) {
            duxTextView.setVisibility(0);
        }
        if (comments != null) {
            size = comments.size();
        }
        if (i >= size) {
            if (duxTextView != null) {
                duxTextView.setVisibility(8);
            }
        } else if (duxTextView != null) {
            C912940Zkv.LIZ.getClass();
            ILiveService iLiveServiceLIZIZ = C912940Zkv.LIZIZ();
            if (iLiveServiceLIZIZ != null) {
                SpannableStringBuilder spannableStringBuilder = new SpannableStringBuilder();
                if (comments != null) {
                    emoji = comments.get(i);
                }
                emoji = iLiveServiceLIZIZ.parseEmoji(spannableStringBuilder.append(emoji), C915890Zpg.LIZIZ(18));
            }
            duxTextView.setText(emoji);
            GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_jarvis_UserActionLancet_setOnClickListener_com_ss_android_ugc_aweme_lancet_ViewClickLancet_setOnClickListener_com_ss_android_ugc_aweme_lancet_BstHook_setOnClickListener_com_ss_android_ugc_aweme_lancet_AdViewClickLancet_setOnClickListener_com_bytedance_timon_scenecontext_lancet_SceneContextLancet$ViewLancet_setOnClickListener(duxTextView, new View.OnClickListener() { // from class: X.0ZpM
                @Override // android.view.View.OnClickListener
                public final void onClick(View view) {
                    ViewEventTracker.onViewClick(view);
                    if (PreinstallUtils.LIZIZ(ApplicationHolder.getApplication())) {
                        LIZ(this, view);
                    } else {
                        OperateMonitor.onClick(view, ViewOnClickListenerC915690ZpM.class.getName());
                        LIZ(this, view);
                    }
                }

                public static void LIZ(ViewOnClickListenerC915690ZpM viewOnClickListenerC915690ZpM, View view) {
                    String str;
                    C915730ZpQ c915730ZpQ = viewOnClickListenerC915690ZpM.a;
                    Bundle bundle = new Bundle();
                    List<String> list = comments;
                    int i2 = i;
                    String simpleName = null;
                    if (list != null) {
                        str = list.get(i2);
                    } else {
                        str = null;
                    }
                    bundle.putString("pre_entry_chat_string", str);
                    c915730ZpQ.LIZJ(bundle, UGCMonitor.EVENT_COMMENT);
                    int i3 = BottomGuideWidget.B;
                    C916540Zqj.LIZJ(viewOnClickListenerC915690ZpM.a.getMAweme(), viewOnClickListenerC915690ZpM.a.getMVhPreviewContext(), 2, MapsKt__MapsKt.hashMapOf(TuplesKt.to("click_type", UGCMonitor.EVENT_COMMENT), TuplesKt.to("comment_order", String.valueOf(i + 1))));
                    try {
                        if (ReplayContext.LJFF.LIZIZ && C0XNL.LIZLLL.LIZIZ()) {
                            String strLIZ = v2.LIZ();
                            StringBuilder sb = new StringBuilder();
                            sb.append(System.currentTimeMillis());
                            sb.append(",2,");
                            sb.append(viewOnClickListenerC915690ZpM.toString());
                            sb.append(',');
                            if (view != null) {
                                simpleName = view.getClass().getSimpleName();
                            }
                            sb.append(simpleName);
                            sb.append(',');
                            sb.append(strLIZ);
                            C0XNL.LIZJ.LIZ(sb.toString());
                        }
                    } catch (Exception e) {
                        CatcherTrace.reportThrowable(e, "c.s.a.u.aw.f.w.bottomguide.v.EmojiBottomGuideView$bindEmojiHolder$1$1", "com_ss_android_ugc_aweme_feed_widget_bottomguide_view_EmojiBottomGuideView$bindEmojiHolder$1$1_com_bytedance_android_replay_business_touch_TouchEventLancet_onClick", "java/lang/Exception", ProfileManager.VERSION);
                    }
                }
            });
            duxTextView.addOnLayoutChangeListener(new View.OnLayoutChangeListener() { // from class: X.0X21
                @Override // android.view.View.OnLayoutChangeListener
                public final void onLayoutChange(View view, int i2, int i3, int i4, int i5, int i6, int i7, int i8, int i9) {
                    boolean z;
                    TextView textView;
                    int i10 = i8 - i6;
                    if (i10 != 0 && i4 - i2 != i10) {
                        z = true;
                    } else {
                        z = false;
                    }
                    if ((view instanceof TextView) && (textView = (TextView) view) != null && z) {
                        Layout layout = textView.getLayout();
                        if (layout.getLineCount() == 1 && layout.getEllipsisCount(0) > 0) {
                            textView.setVisibility(8);
                        } else {
                            textView.setVisibility(0);
                        }
                    }
                }
            });
            TimonTransmit.android_view_View_post(duxTextView, new Runnable() { // from class: X.08W2
                public CallbackRunnable _d_p;

                @Override // java.lang.Runnable
                public final void run() {
                    Layout layout = duxTextView.getLayout();
                    if (layout != null && layout.getLineCount() == 1 && layout.getEllipsisCount(0) > 0) {
                        duxTextView.setVisibility(8);
                    }
                }
            });
        }
    }
}

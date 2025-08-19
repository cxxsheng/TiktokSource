package X;

import Y.AConsumerS174S0000000_3;
import Y.AConsumerS91S0100000_3;
import android.graphics.drawable.GradientDrawable;
import android.text.TextUtils;
import android.view.LayoutInflater;
import android.view.View;
import android.view.ViewGroup;
import android.widget.ImageView;
import android.widget.TextView;
import android.widget.Toast;
import androidx.lifecycle.Lifecycle;
import androidx.lifecycle.LifecycleOwner;
import com.GlobalProxyLancet;
import com.bytedance.android.live.core.log.ALogger;
import com.bytedance.android.live.core.tetris.widgets.LiveWidget;
import com.bytedance.android.live.core.utils.ImageUtil;
import com.bytedance.android.livesdk.chatroom.bl.PlatformMessageHelper;
import com.bytedance.android.livesdk.chatroom.utils.LiveImageUtils;
import com.bytedance.android.livesdk.chatroom.widget.CommonToastLayout;
import com.bytedance.android.livesdk.config.SSettingKey;
import com.bytedance.android.livesdk.widget.LiveDialog;
import com.bytedance.android.livesdkapi.depend.message.MessageType;
import com.bytedance.android.livesdkapi.message.Text;
import com.bytedance.common.profilesdk.ProfileManager;
import com.bytedance.memoryx.StringBuilderCache;
import com.bytedance.qss.common.catcher.CatcherTrace;
import com.ss.android.ugc.aweme.R;
import com.ss.ugc.live.sdk.message.data.IMessage;
import com.ss.ugc.live.sdk.message.interfaces.IMessageManager;
import com.ss.ugc.live.sdk.msg.replay.IReplayMessageManager;
import io.reactivex.Single;
import io.reactivex.android.schedulers.AndroidSchedulers;
import java.util.HashSet;
import java.util.concurrent.TimeUnit;

/* renamed from: X.06lG, reason: invalid class name and case insensitive filesystem */
/* loaded from: classes34.dex */
public final class C1742306lG extends LiveWidget implements InterfaceC1543005uD {
    public boolean a;
    public final C1742506lI b = new C06ON() { // from class: X.06lI
    };
    public AnonymousClass0636 c;

    @Override // com.bytedance.android.live.core.tetris.widgets.LiveWidget, com.bytedance.android.logsdk.collect.data.ITrackData
    public final String getSpm() {
        return "a100.a100.a254";
    }

    @Override // com.bytedance.android.live.core.tetris.widgets.LiveWidget, com.bytedance.livesdk.preview.merge.AbsMergeWidget, X.AbstractC925760a5b, com.bytedance.ies.sdk.widgets.Widget, androidx.lifecycle.LifecycleEventObserver
    public final void onStateChanged(LifecycleOwner lifecycleOwner, Lifecycle.Event event) {
        super.onStateChanged(lifecycleOwner, event);
    }

    @Override // X.InterfaceC1445020nb7
    public final /* synthetic */ void qh1() {
    }

    @Override // com.bytedance.android.live.core.tetris.widgets.LiveWidget, com.bytedance.ies.sdk.widgets.Widget
    public final void onStart() {
        super.onStart();
        this.a = false;
    }

    @Override // com.bytedance.android.live.core.tetris.widgets.LiveWidget, com.bytedance.ies.sdk.widgets.Widget
    public final void onStop() {
        super.onStop();
        this.a = true;
    }

    @Override // com.bytedance.android.live.core.tetris.widgets.LiveWidget, com.bytedance.livesdk.preview.merge.AbsMergeWidget, com.bytedance.ies.sdk.widgets.Widget
    public final void onDestroy() {
        IReplayMessageManager iReplayMessageManager;
        super.onDestroy();
        C1633706Lc.LIZLLL(this);
        if (this.c != null) {
            IMessageManager iMessageManager = (IMessageManager) this.dataCenter.get("data_message_manager");
            AnonymousClass0636 anonymousClass0636 = this.c;
            if ((iMessageManager instanceof IReplayMessageManager) && (iReplayMessageManager = (IReplayMessageManager) iMessageManager) != null) {
                iReplayMessageManager.removeReplayMessageListener(anonymousClass0636);
            }
            this.c = null;
        }
        C1572805z1.LJIILL(getComponentContext(), InterfaceC1543005uD.class);
    }

    /* JADX WARN: Multi-variable type inference failed */
    /* JADX WARN: Type inference failed for: r3v0, types: [X.0636, X.0638] */
    @Override // com.bytedance.android.live.core.tetris.widgets.LiveWidget, com.bytedance.ies.sdk.widgets.Widget
    public final void onCreate() {
        IReplayMessageManager iReplayMessageManager;
        super.onCreate();
        C1633706Lc.LIZJ(this);
        if (C1529505s2.LIZ.getValue().booleanValue()) {
            final HashSet hashSet = new HashSet();
            hashSet.add(Integer.valueOf(MessageType.COMMON_TOAST.getIntType()));
            IMessageManager iMessageManager = (IMessageManager) this.dataCenter.get("data_message_manager");
            final HashSet hashSet2 = new HashSet();
            final C1916907Wa c1916907Wa = new C1916907Wa(0);
            ?? r3 = new AnonymousClass0638(hashSet, hashSet2, c1916907Wa) { // from class: X.0636
                @Override // com.ss.ugc.live.sdk.message.interfaces.OnMessageListener
                public final void onMessage(IMessage iMessage) {
                    if (iMessage instanceof C1924207Yv) {
                        this.d.rx0((C1924207Yv) iMessage);
                    }
                }
            };
            this.c = r3;
            if ((iMessageManager instanceof IReplayMessageManager) && (iReplayMessageManager = (IReplayMessageManager) iMessageManager) != 0) {
                iReplayMessageManager.LJI(r3);
            }
        }
        if (C1572805z1.LJIILIIL(getComponentContext())) {
            C1572805z1.LJIILJJIL(getComponentContext(), InterfaceC1543005uD.class, this);
        }
    }

    public static String Ig(String str) {
        if (str.length() == 9) {
            StringBuilder sb = StringBuilderCache.get();
            sb.append("#");
            sb.append(str.substring(7, 9));
            sb.append(str.substring(1, 7));
            return StringBuilderCache.release(sb);
        }
        return str;
    }

    @Override // X.InterfaceC1543005uD
    public final void rx0(C1924207Yv c1924207Yv) {
        GradientDrawable gradientDrawable;
        int iLIZJ;
        int i;
        if (new SSettingKey<Boolean>() { // from class: X.06lH
            {
                Boolean bool = Boolean.TRUE;
            }
        }.getValue().booleanValue() && this.a) {
            return;
        }
        Text displayText = c1924207Yv.getBaseMessage().getDisplayText();
        if (displayText == null) {
            PlatformMessageHelper.INSTANCE.onMessageFinish();
            return;
        }
        displayText.getPieces();
        if (c1924207Yv.d == null) {
            c1924207Yv.d = "#ff9d5c";
        }
        if (c1924207Yv.e == null) {
            c1924207Yv.e = "#ff5c67";
        }
        if (c1924207Yv.f == null) {
            c1924207Yv.f = "#ffffff";
        }
        CommonToastLayout commonToastLayout = (CommonToastLayout) LayoutInflater.from(this.context).inflate(R.layout.__res_0x7f0d4221, (ViewGroup) null);
        commonToastLayout.setOnDetachListener(this.b);
        View viewCom_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById = GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById(commonToastLayout, R.id.container);
        TextView textView = (TextView) GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById(commonToastLayout, R.id.tv_content);
        ImageView imageView = (ImageView) GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById(commonToastLayout, R.id.nqn);
        int iCom_ss_android_ugc_aweme_lancet_ColorLancet_parseColor = GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ColorLancet_parseColor("#ff9d5c");
        int iCom_ss_android_ugc_aweme_lancet_ColorLancet_parseColor2 = GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ColorLancet_parseColor("#ff5c67");
        try {
            String strIg = Ig(c1924207Yv.d);
            String strIg2 = Ig(c1924207Yv.e);
            iCom_ss_android_ugc_aweme_lancet_ColorLancet_parseColor = GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ColorLancet_parseColor(strIg);
            iCom_ss_android_ugc_aweme_lancet_ColorLancet_parseColor2 = GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ColorLancet_parseColor(strIg2);
        } catch (Exception e) {
            CatcherTrace.reportThrowable(e, "c.b.a.li.ch.vie2.com221", "ctoaands", "java/lang/Exception", ProfileManager.VERSION);
            ALogger.stacktrace(6, "CommonToastWidget", e.getStackTrace());
        }
        int i2 = 0;
        int[] iArr = {iCom_ss_android_ugc_aweme_lancet_ColorLancet_parseColor, iCom_ss_android_ugc_aweme_lancet_ColorLancet_parseColor2};
        if (C1639130seC.LIZ(this.context)) {
            gradientDrawable = new GradientDrawable(GradientDrawable.Orientation.RIGHT_LEFT, iArr);
        } else {
            gradientDrawable = new GradientDrawable(GradientDrawable.Orientation.LEFT_RIGHT, iArr);
        }
        gradientDrawable.setCornerRadius(C1621630sBy.LIZJ(8.0f));
        viewCom_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById.setBackgroundDrawable(gradientDrawable);
        if (c1924207Yv.h != null) {
            imageView.setVisibility(0);
            if (c1924207Yv.i > 0 && c1924207Yv.j > 0) {
                ViewGroup.LayoutParams layoutParams = imageView.getLayoutParams();
                layoutParams.width = c1924207Yv.i;
                layoutParams.height = c1924207Yv.j;
                imageView.requestLayout();
                LiveImageUtils.LJIIL(imageView, c1924207Yv.h, imageView.getWidth(), imageView.getHeight());
            } else {
                ImageUtil.LJ(imageView, c1924207Yv.h, 0);
            }
        } else {
            imageView.setVisibility(8);
        }
        String defaultPattern = displayText.getDefaultPattern();
        if (!TextUtils.isEmpty(displayText.getKey()) && C2361391HPa.LIZIZ().LIZ(displayText.getKey()) != null) {
            defaultPattern = C2361391HPa.LIZIZ().LIZ(displayText.getKey());
            if (TextUtils.isEmpty(displayText.getDefaultPattern())) {
                C2361401HPb.LIZ().LIZIZ(displayText.getKey(), defaultPattern, "");
            }
        }
        textView.setText(C1596160rWt.LJIIIIZZ(defaultPattern, displayText));
        int i3 = c1924207Yv.g;
        if (i3 != 0) {
            if (i3 != 2) {
                i = 17;
                iLIZJ = 0;
            } else {
                iLIZJ = C1621630sBy.LIZJ(64.0f);
                i = 80;
            }
        } else {
            iLIZJ = C1621630sBy.LIZJ(72.0f);
            i = 48;
        }
        if (c1924207Yv.k) {
            LiveDialog.Builder builder = new LiveDialog.Builder(this.context, 0);
            builder.LIZ.LJ = commonToastLayout;
            LiveDialog liveDialogLJII = builder.LJII();
            int i4 = c1924207Yv.c;
            if (i4 > 0) {
                ((InterfaceC1419010mvA) Single.timer(i4, TimeUnit.SECONDS).observeOn(AndroidSchedulers.mainThread()).as(autoDispose())).LIZJ(new AConsumerS91S0100000_3(liveDialogLJII, 357), new AConsumerS174S0000000_3(14));
                return;
            }
            return;
        }
        Toast toast = new Toast(this.context.getApplicationContext());
        toast.setView(commonToastLayout);
        toast.setGravity(i, 0, iLIZJ);
        int i5 = c1924207Yv.c;
        if (i5 > 0) {
            i2 = i5;
        }
        toast.setDuration(i2);
        GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_view_OperateLancet_toastShow_com_ss_android_ugc_aweme_lancet_DesignBugFixLancet_show(toast);
    }
}

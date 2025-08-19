package X;

import Y.ACListenerS41S0100000_3;
import Y.AConsumerS91S0100000_3;
import android.widget.ImageView;
import android.widget.LinearLayout;
import android.widget.TextView;
import androidx.lifecycle.Observer;
import com.GlobalProxyLancet;
import com.bytedance.android.live.core.log.ALogger;
import com.bytedance.android.livesdk.chatroom.utils.LiveImageUtils;
import com.bytedance.ies.sdk.widgets.KVData;
import io.reactivex.Observable;
import io.reactivex.android.schedulers.AndroidSchedulers;
import java.util.concurrent.TimeUnit;
import kotlin.Function;
import kotlin.jvm.functions.Function1;
import kotlin.jvm.internal.ALambdaS476S0200000_3;
import kotlin.jvm.internal.ALambdaS887S0100000_3;
import kotlin.jvm.internal.FunctionAdapter;
import kotlin.jvm.internal.FunctionReferenceImpl;
import kotlin.jvm.internal.Intrinsics;

/* renamed from: X.06V2, reason: invalid class name */
/* loaded from: classes34.dex */
public /* synthetic */ class C06V2 implements Observer, FunctionAdapter {
    public final /* synthetic */ C06V1 a;

    public C06V2(C06V1 c06v1) {
        this.a = c06v1;
    }

    public final boolean equals(Object obj) {
        if ((obj instanceof Observer) && (obj instanceof FunctionAdapter)) {
            return Intrinsics.areEqual(getFunctionDelegate(), ((FunctionAdapter) obj).getFunctionDelegate());
        }
        return false;
    }

    @Override // kotlin.jvm.internal.FunctionAdapter
    public final Function<?> getFunctionDelegate() {
        return new FunctionReferenceImpl(1, this.a, C06V1.class, "onChange", "onChange(Lcom/bytedance/ies/sdk/widgets/KVData;)V", 0);
    }

    public final int hashCode() {
        return getFunctionDelegate().hashCode();
    }

    @Override // androidx.lifecycle.Observer
    public final void onChanged(Object obj) {
        C06V5 c06v5;
        C06V3 c06v3;
        KVData kVData = (KVData) obj;
        C06V1 c06v1 = this.a;
        c06v1.getClass();
        if (kVData != null) {
            String key = kVData.getKey();
            if (key.hashCode() == -738124344 && key.equals("cmd_official_inspector") && (c06v5 = (C06V5) kVData.getData()) != null && c06v5.LIZ == 0 && (c06v3 = c06v5.LIZIZ) != null && c06v1.isViewValid()) {
                if (c06v1.e) {
                    ALogger.e("OfficialInspectorWidget", "widget is showing when onShowStart");
                    return;
                }
                c06v1.e = true;
                c06v1.Ig();
                LinearLayout linearLayout = c06v1.a;
                if (linearLayout != null) {
                    linearLayout.setAlpha(0.0f);
                }
                LinearLayout linearLayout2 = c06v1.a;
                if (linearLayout2 != null) {
                    linearLayout2.setVisibility(0);
                }
                ImageView imageView = c06v1.b;
                if (imageView != null) {
                    imageView.setVisibility(0);
                }
                TextView textView = c06v1.c;
                if (textView != null) {
                    textView.setVisibility(0);
                }
                TextView textView2 = c06v1.d;
                if (textView2 != null) {
                    textView2.setVisibility(0);
                }
                ImageView imageView2 = c06v1.b;
                if (imageView2 != null) {
                    imageView2.setImageBitmap(null);
                }
                c06v1.Kg();
                if (c06v3.LIZ) {
                    TextView textView3 = c06v1.c;
                    if (textView3 != null) {
                        textView3.setVisibility(0);
                    }
                    TextView textView4 = c06v1.c;
                    if (textView4 != null) {
                        textView4.setText(c06v3.LJ);
                    }
                } else {
                    TextView textView5 = c06v1.c;
                    if (textView5 != null) {
                        textView5.setVisibility(8);
                    }
                }
                TextView textView6 = c06v1.d;
                if (textView6 != null) {
                    textView6.setText(c06v3.LJFF);
                }
                c06v1.f = LiveImageUtils.LJIIJ(c06v3.LIZIZ).observeOn(AndroidSchedulers.mainThread()).subscribe(new AConsumerS91S0100000_3((Function1) new ALambdaS476S0200000_3(c06v1, c06v3, 12), 54), new AConsumerS91S0100000_3((Function1) new ALambdaS476S0200000_3(c06v3, c06v1, 13), 54));
                c06v1.g = Observable.timer(c06v3.LIZLLL, TimeUnit.SECONDS).observeOn(AndroidSchedulers.mainThread()).onErrorReturnItem(-1L).subscribe(new AConsumerS91S0100000_3((Function1) new ALambdaS887S0100000_3(c06v1, 110), 54));
                LinearLayout linearLayout3 = c06v1.a;
                if (linearLayout3 == null) {
                    return;
                }
                GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_jarvis_UserActionLancet_setOnClickListener_com_ss_android_ugc_aweme_lancet_ViewClickLancet_setOnClickListener_com_ss_android_ugc_aweme_lancet_AdViewClickLancet_setOnClickListener_com_bytedance_timon_scenecontext_lancet_SceneContextLancet$ViewLancet_setOnClickListener(linearLayout3, new ACListenerS41S0100000_3(c06v1, 81));
            }
        }
    }
}

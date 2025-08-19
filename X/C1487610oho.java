package X;

import android.view.View;
import android.view.animation.Animation;
import android.view.animation.AnimationUtils;
import android.widget.ImageView;
import android.widget.TextView;
import androidx.lifecycle.Lifecycle;
import androidx.lifecycle.LifecycleOwner;
import com.GlobalProxyLancet;
import com.bytedance.android.live.base.model.user.User;
import com.bytedance.android.live.core.log.ALogger;
import com.bytedance.android.live.core.tetris.widgets.LiveRecyclableWidget;
import com.bytedance.android.livesdkapi.depend.model.live.Room;
import com.bytedance.common.utility.UIUtils;
import com.bytedance.ies.sdk.widgets.KVData;
import com.ss.android.ugc.aweme.R;
import com.ss.android.ugc.aweme.compat.nullable.Observer;
import io.reactivex.disposables.Disposable;

/* renamed from: X.0oho, reason: invalid class name and case insensitive filesystem */
/* loaded from: classes25.dex */
public final class C1487610oho extends LiveRecyclableWidget implements InterfaceC1487650ohs, Observer<KVData> {
    public C1487620ohp a;
    public boolean b;
    public TextView c;
    public Room d;
    public ImageView e;
    public View f;
    public boolean g;
    public Disposable h;
    public Animation i;

    @Override // com.bytedance.ies.sdk.widgets.Widget
    public final int getLayoutId() {
        return R.layout.__res_0x7f0d42da;
    }

    @Override // com.bytedance.android.livesdk.chatroom.viewmodule.IWidget
    public final /* synthetic */ String getLogTag() {
        return getClass().getName();
    }

    @Override // com.bytedance.android.live.core.tetris.widgets.LiveWidget, com.bytedance.android.logsdk.collect.data.ITrackData
    public final String getSpm() {
        return "a100.a100.a123";
    }

    @Override // com.bytedance.android.livesdk.chatroom.viewmodule.IWidget
    public final /* synthetic */ void logThrowable(Throwable th) {
        ALogger.stacktrace(6, getLogTag(), th.getStackTrace());
    }

    @Override // com.bytedance.android.live.core.tetris.widgets.LiveRecyclableWidget, com.bytedance.android.live.core.tetris.widgets.LiveWidget, com.bytedance.livesdk.preview.merge.AbsMergeWidget, X.AbstractC925760a5b, com.bytedance.ies.sdk.widgets.Widget, androidx.lifecycle.LifecycleEventObserver
    public final void onStateChanged(LifecycleOwner lifecycleOwner, Lifecycle.Event event) {
        super.onStateChanged(lifecycleOwner, event);
    }

    @Override // X.InterfaceC1487650ohs
    public final boolean x41() {
        return this.b;
    }

    public final void Ig() {
        Disposable disposable = this.h;
        if (disposable != null) {
            disposable.dispose();
        }
        Animation animationLoadAnimation = AnimationUtils.loadAnimation(this.context, R.anim.ttlive_alpha_out);
        this.i = animationLoadAnimation;
        animationLoadAnimation.setAnimationListener(new Animation.AnimationListener() { // from class: X.0ohr
            @Override // android.view.animation.Animation.AnimationListener
            public final void onAnimationRepeat(Animation animation) {
            }

            @Override // android.view.animation.Animation.AnimationListener
            public final void onAnimationStart(Animation animation) {
            }

            @Override // android.view.animation.Animation.AnimationListener
            public final void onAnimationEnd(Animation animation) {
                UIUtils.setViewVisibility(this.a.f, 8);
                C1487620ohp c1487620ohp = this.a.a;
                if (c1487620ohp != null) {
                    c1487620ohp.LJJJJLI();
                }
            }
        });
        this.f.startAnimation(this.i);
        this.b = false;
    }

    @Override // com.bytedance.android.live.core.tetris.widgets.LiveRecyclableWidget
    public final void onUnload() {
        this.a.detachView();
        this.dataCenter.removeObserver(this);
        this.f.setVisibility(8);
        this.b = false;
        Disposable disposable = this.h;
        if (disposable != null) {
            disposable.dispose();
        }
        Animation animation = this.i;
        if (animation != null) {
            animation.cancel();
        }
    }

    @Override // androidx.lifecycle.Observer
    public final void onChanged(Object obj) {
        KVData kVData = (KVData) obj;
        if (kVData != null) {
            String key = kVData.getKey();
            key.getClass();
            if (key.equals("data_user_in_room")) {
                boolean z = kVData.getData() instanceof User;
            }
        }
    }

    @Override // com.bytedance.android.live.core.tetris.widgets.LiveRecyclableWidget
    public final void onInit(Object... objArr) {
        this.a = new C1487620ohp();
        this.c = (TextView) GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById(this.contentView, R.id.u8n);
        this.e = (ImageView) GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById(this.contentView, R.id.r0c);
        this.f = GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById(this.contentView, R.id.u9h);
    }

    @Override // com.bytedance.android.live.core.tetris.widgets.LiveRecyclableWidget
    public final void onLoad(Object... objArr) {
        this.d = (Room) this.dataCenter.get("data_room");
        this.g = ((Boolean) this.dataCenter.get("data_is_anchor", (String) Boolean.FALSE)).booleanValue();
        this.dataCenter.observeForever("data_user_in_room", this);
        this.a.attachView(this);
    }

    /* JADX WARN: Removed duplicated region for block: B:51:0x020d A[Catch: Exception -> 0x0292, TRY_LEAVE, TryCatch #4 {Exception -> 0x0292, blocks: (B:42:0x01af, B:44:0x01c2, B:46:0x01cc, B:48:0x01ee, B:50:0x0206, B:51:0x020d), top: B:95:0x01af }] */
    @Override // X.InterfaceC1487650ohs
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct add '--show-bad-code' argument
    */
    public final void ZZ0(X.C2572809vv r21) throws org.json.JSONException {
        /*
            Method dump skipped, instructions count: 848
            To view this dump add '--comments-level debug' option
        */
        throw new UnsupportedOperationException("Method not decompiled: X.C1487610oho.ZZ0(X.09vv):void");
    }

    /* JADX WARN: Can't fix incorrect switch cases order, some code will duplicate */
    /* JADX WARN: Failed to restore switch over string. Please report as a decompilation issue */
    /* JADX WARN: Removed duplicated region for block: B:9:0x0024  */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct add '--show-bad-code' argument
    */
    public void onClickEvent(java.lang.String r18, java.lang.String r19) {
        /*
            Method dump skipped, instructions count: 1024
            To view this dump add '--comments-level debug' option
        */
        throw new UnsupportedOperationException("Method not decompiled: X.C1487610oho.onClickEvent(java.lang.String, java.lang.String):void");
    }
}

package X;

import android.R;
import android.content.Intent;
import android.os.Parcelable;
import android.view.View;
import android.view.ViewGroup;
import androidx.fragment.app.FragmentActivity;
import androidx.lifecycle.Lifecycle;
import androidx.lifecycle.LifecycleOwner;
import androidx.lifecycle.OnLifecycleEvent;
import com.GlobalProxyLancet;
import com.bytedance.objectcontainer.ObjectContainer;
import com.ss.android.ugc.aweme.ByteXGenericLifecycleObserver;
import com.ss.android.ugc.aweme.mediachoose.helper.MediaModel;
import com.ss.android.ugc.aweme.shortvideo.ShortVideoContext;
import java.util.ArrayList;
import kotlin.Lazy;
import kotlin.LazyKt__LazyJVMKt;
import kotlin.jvm.internal.ALambdaS847S0100000_16;
import kotlin.jvm.internal.ALambdaS94S0400000_16;
import kotlin.jvm.internal.Intrinsics;

/* renamed from: X.0Qjz, reason: invalid class name and case insensitive filesystem */
/* loaded from: classes9.dex */
public final class C683040Qjz implements C0QLQ, ByteXGenericLifecycleObserver {
    public final FragmentActivity a;
    public final ObjectContainer b;
    public final Lazy c;
    public final Lazy d;

    @Override // X.C0QLQ
    public final boolean LIZIZ() {
        return false;
    }

    @Override // androidx.lifecycle.LifecycleEventObserver
    public final void onStateChanged(LifecycleOwner lifecycleOwner, Lifecycle.Event event) {
        if (event == Lifecycle.Event.ON_STOP) {
            onStop();
        }
    }

    @Override // X.C0QLQ
    public final void quit() {
    }

    @OnLifecycleEvent(Lifecycle.Event.ON_STOP)
    public final void onStop() {
        this.a.finish();
    }

    @Override // X.C0QLQ
    public final void LIZ(Intent data) {
        Intrinsics.checkNotNullParameter(data, "data");
        data.putExtra("extra_photo_page_to_publish_page", true);
        C0R66.LJIIIIZZ(this.b, this.a).getLifecycle().addObserver(this);
        Parcelable parcelableExtra = data.getParcelableExtra("key_short_video_context");
        Intrinsics.checkNotNull(parcelableExtra);
        ShortVideoContext shortVideoContext = (ShortVideoContext) parcelableExtra;
        ArrayList parcelableArrayListExtra = data.getParcelableArrayListExtra("key_choose_media_data");
        if (parcelableArrayListExtra == null) {
            return;
        }
        ViewGroup viewGroup = (ViewGroup) this.a.findViewById(R.id.content);
        GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ViewInflateLancet_setLayoutParams((View) this.d.getValue(), new ViewGroup.LayoutParams(-1, -1));
        ((View) this.d.getValue()).setClickable(true);
        viewGroup.addView((View) this.d.getValue());
        C683010Qjw.LJ(parcelableArrayListExtra, new ALambdaS847S0100000_16(this, 1142), new ALambdaS94S0400000_16(shortVideoContext, (ShortVideoContext) parcelableArrayListExtra, (ArrayList<MediaModel>) this, (C683040Qjz) data, (Intent) 52));
    }

    public C683040Qjz(ObjectContainer diContainer, FragmentActivity activity) {
        Intrinsics.checkNotNullParameter(activity, "activity");
        Intrinsics.checkNotNullParameter(diContainer, "diContainer");
        this.a = activity;
        this.b = diContainer;
        this.c = LazyKt__LazyJVMKt.lazy(new ALambdaS847S0100000_16(this, 1143));
        this.d = LazyKt__LazyJVMKt.lazy(new ALambdaS847S0100000_16(this, 1144));
    }
}

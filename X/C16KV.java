package X;

import android.view.LayoutInflater;
import android.view.View;
import android.view.ViewGroup;
import androidx.lifecycle.Lifecycle;
import androidx.lifecycle.LifecycleOwner;
import com.GlobalProxyLancet;
import com.bytedance.jedi.ext.adapter.JediSimpleViewHolder;
import com.bytedance.jedi.ext.adapter.JediViewHolder;
import com.ss.android.ugc.aweme.R;
import com.ss.android.ugc.aweme.base.arch.JediBaseSingleTypeAdapter;
import com.ss.android.ugc.aweme.feed.model.Aweme;
import kotlin.jvm.internal.Intrinsics;

/* renamed from: X.16KV, reason: invalid class name */
/* loaded from: classes38.dex */
public final class C16KV extends JediBaseSingleTypeAdapter<Aweme> {
    public InterfaceC1477705jg A;
    public final LifecycleOwner z;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public C16KV(LifecycleOwner parent) {
        super(parent, (C1513105pO) null, 6);
        Intrinsics.checkNotNullParameter(parent, "parent");
        this.z = parent;
    }

    @Override // com.ss.android.ugc.aweme.base.arch.JediBaseSingleTypeAdapter
    public final JediViewHolder LLLLZ(ViewGroup parent) throws Throwable {
        Intrinsics.checkNotNullParameter(parent, "parent");
        final View viewCom_ss_android_ugc_aweme_lancet_ViewInflateLancet_inflate = GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ViewInflateLancet_inflate(LayoutInflater.from(parent.getContext()), R.layout.__res_0x7f0d298b, parent, false);
        Intrinsics.checkNotNullExpressionValue(viewCom_ss_android_ugc_aweme_lancet_ViewInflateLancet_inflate, "inflate(...)");
        final InterfaceC1477705jg interfaceC1477705jg = this.A;
        return new JediSimpleViewHolder<Aweme>(viewCom_ss_android_ugc_aweme_lancet_ViewInflateLancet_inflate, interfaceC1477705jg) { // from class: X.10Z5
            public final C1018130cUa a;

            @Override // com.bytedance.jedi.ext.adapter.JediSimpleViewHolder, com.bytedance.jedi.ext.adapter.JediViewHolder, androidx.lifecycle.LifecycleEventObserver
            public final void onStateChanged(LifecycleOwner lifecycleOwner, Lifecycle.Event event) {
                super.onStateChanged(lifecycleOwner, event);
            }

            @Override // com.bytedance.jedi.ext.adapter.JediSimpleViewHolder
            public final void onBind(Aweme aweme) {
                Aweme item = aweme;
                Intrinsics.checkNotNullParameter(item, "item");
                this.a.x2(0, item, true);
            }

            /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
            {
                super(viewCom_ss_android_ugc_aweme_lancet_ViewInflateLancet_inflate);
                Intrinsics.checkNotNullParameter(viewCom_ss_android_ugc_aweme_lancet_ViewInflateLancet_inflate, "view");
                this.a = new C1018130cUa(viewCom_ss_android_ugc_aweme_lancet_ViewInflateLancet_inflate, null, interfaceC1477705jg);
            }
        };
    }
}

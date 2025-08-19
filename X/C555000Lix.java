package X;

import Y.ACListenerS50S0100000_13;
import android.view.View;
import androidx.fragment.app.Fragment;
import androidx.recyclerview.widget.RecyclerView;
import com.GlobalProxyLancet;
import com.bytedance.dux.image.DuxImageView;
import com.bytedance.dux.text.DuxTextView;
import com.ss.android.ugc.aweme.R;
import com.ss.android.ugc.aweme.feed.model.Aweme;
import kotlin.Lazy;
import kotlin.LazyKt__LazyJVMKt;
import kotlin.jvm.internal.ALambdaS844S0100000_13;
import kotlin.jvm.internal.Intrinsics;

/* renamed from: X.0Lix, reason: invalid class name and case insensitive filesystem */
/* loaded from: classes6.dex */
public class C555000Lix extends RecyclerView.ViewHolder {
    public final Fragment a;
    public final DuxTextView b;
    public final DuxTextView c;
    public final DuxImageView d;
    public Aweme e;
    public final Lazy f;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public C555000Lix(Fragment fragment, View view) {
        super(view);
        Intrinsics.checkNotNullParameter(view, "view");
        Intrinsics.checkNotNullParameter(fragment, "fragment");
        this.a = fragment;
        this.b = (DuxTextView) C1214150hak.LJ(R.id._4gs_res_0x7f0ac5bb, view);
        this.c = (DuxTextView) C1214150hak.LJ(R.id._4gc_res_0x7f0ac5ab, view);
        this.d = (DuxImageView) C1214150hak.LJ(R.id.zd_, view);
        this.f = LazyKt__LazyJVMKt.lazy(new ALambdaS844S0100000_13(this, 623));
        GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_jarvis_UserActionLancet_setOnClickListener_com_ss_android_ugc_aweme_lancet_ViewClickLancet_setOnClickListener_com_ss_android_ugc_aweme_lancet_BstHook_setOnClickListener_com_ss_android_ugc_aweme_lancet_AdViewClickLancet_setOnClickListener_com_bytedance_timon_scenecontext_lancet_SceneContextLancet$ViewLancet_setOnClickListener(this.itemView, new ACListenerS50S0100000_13(this, 222));
    }
}

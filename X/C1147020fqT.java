package X;

import android.content.Context;
import android.view.View;
import android.view.ViewGroup;
import com.bytedance.nita.Nita;
import com.bytedance.nita.api.AbsGlobalNitaView;
import com.bytedance.nita.api.NitaSchdulerType;
import com.bytedance.nita.view.NitaViewFactory;
import com.ss.android.ugc.aweme.R;
import kotlin.jvm.internal.Intrinsics;

/* renamed from: X.0fqT, reason: invalid class name and case insensitive filesystem */
/* loaded from: classes19.dex */
public final class C1147020fqT extends AbsGlobalNitaView {
    public final String a = "VideoCountPendantNitaView";
    public ViewOnClickListenerC1129930fOu b;

    @Override // com.bytedance.nita.api.INitaView
    public final int[] layoutResIds() {
        return new int[]{0};
    }

    @Override // com.bytedance.nita.api.INitaView
    public final int theme() {
        return R.style.__res_0x7f1200b0;
    }

    @Override // com.bytedance.nita.api.AbsNitaView, com.bytedance.nita.api.INitaView
    public final String viewTag() {
        return "dylite_video_count_pendant_nitaview";
    }

    @Override // com.bytedance.nita.api.INitaView
    public final NitaSchdulerType schdulerType() {
        return NitaSchdulerType.AT_ONCE;
    }

    @Override // com.bytedance.nita.api.AbsNitaView, com.bytedance.nita.api.INitaView
    public final NitaViewFactory viewFactory() {
        return new NitaViewFactory() { // from class: X.0fqU
            @Override // com.bytedance.nita.view.NitaViewFactory
            public final String name() {
                return NitaViewFactory.DefaultImpls.name(this);
            }

            @Override // com.bytedance.nita.view.NitaViewFactory
            public final View inflate(Context context, ViewGroup parent, int i) {
                Intrinsics.checkNotNullParameter(context, "context");
                Intrinsics.checkNotNullParameter(parent, "parent");
                C1147020fqT c1147020fqT = (C1147020fqT) Nita.INSTANCE.getNitaView("dylite_video_count_pendant_nitaview");
                c1147020fqT.getClass();
                c1147020fqT.b = new ViewOnClickListenerC1129930fOu(context);
                return new View(context);
            }
        };
    }
}

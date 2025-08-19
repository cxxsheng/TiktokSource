package X;

import Y.ACListenerS16S0200000_2;
import android.view.LayoutInflater;
import android.view.View;
import android.view.ViewGroup;
import android.widget.ImageView;
import android.widget.TextView;
import androidx.fragment.app.FragmentActivity;
import androidx.recyclerview.widget.RecyclerView;
import com.GlobalProxyLancet;
import com.ss.android.ugc.aweme.R;
import com.ss.android.ugc.aweme.base.model.UrlModel;
import com.ss.android.ugc.aweme.im.sdk.common.ImFrescoHelper;
import com.ss.android.ugc.aweme.im.service.model.IMUser;
import com.ss.android.ugc.aweme.im.test.test_constants.RelationSelectScene;
import com.ss.android.ugc.aweme.im.test.test_pressure.view.viewHolder.TestRelationListVH;
import java.util.ArrayList;
import java.util.List;
import kotlin.jvm.internal.Intrinsics;

/* renamed from: X.05IY, reason: invalid class name */
/* loaded from: classes23.dex */
public final class C05IY extends RecyclerView.Adapter<TestRelationListVH> {
    public final FragmentActivity a;
    public final RelationSelectScene b;
    public final List<IMUser> c;

    @Override // androidx.recyclerview.widget.RecyclerView.Adapter
    public final int getItemViewType(int i) {
        return i;
    }

    @Override // androidx.recyclerview.widget.RecyclerView.Adapter
    public final int getItemCount() {
        return ((ArrayList) this.c).size();
    }

    public C05IY(FragmentActivity fragmentActivity, RelationSelectScene scene) {
        Intrinsics.checkNotNullParameter(scene, "scene");
        this.a = fragmentActivity;
        this.b = scene;
        this.c = new ArrayList();
    }

    @Override // androidx.recyclerview.widget.RecyclerView.Adapter
    public final RecyclerView.ViewHolder onCreateViewHolder(ViewGroup parent, int i) throws Throwable {
        Intrinsics.checkNotNullParameter(parent, "parent");
        View viewCom_ss_android_ugc_aweme_lancet_ViewInflateLancet_inflate = GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ViewInflateLancet_inflate(LayoutInflater.from(parent.getContext()), R.layout.__res_0x7f0d1cef, parent, false);
        Intrinsics.checkNotNull(viewCom_ss_android_ugc_aweme_lancet_ViewInflateLancet_inflate);
        return new TestRelationListVH(viewCom_ss_android_ugc_aweme_lancet_ViewInflateLancet_inflate, this.a, this.b);
    }

    @Override // androidx.recyclerview.widget.RecyclerView.Adapter
    public final void onBindViewHolder(RecyclerView.ViewHolder viewHolder, int i) {
        TestRelationListVH holder = (TestRelationListVH) viewHolder;
        Intrinsics.checkNotNullParameter(holder, "holder");
        IMUser iMUser = (IMUser) ((ArrayList) this.c).get(i);
        if (iMUser != null) {
            holder.getClass();
            UrlModel avatarThumb = iMUser.getAvatarThumb();
            if (avatarThumb != null) {
                C555440Ljf c555440Ljf = new C555440Ljf((ImageView) holder.a.getValue());
                c555440Ljf.LIZ("cause_TestRelationListVH");
                c555440Ljf.LIZ.setUrlModel(avatarThumb);
                ImFrescoHelper.loadFresco(c555440Ljf.LIZ);
            }
            ((TextView) holder.b.getValue()).setText(iMUser.getNickName());
        }
        GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_jarvis_UserActionLancet_setOnClickListener_com_ss_android_ugc_aweme_lancet_ViewClickLancet_setOnClickListener_com_ss_android_ugc_aweme_lancet_BstHook_setOnClickListener_com_ss_android_ugc_aweme_lancet_AdViewClickLancet_setOnClickListener_com_bytedance_timon_scenecontext_lancet_SceneContextLancet$ViewLancet_setOnClickListener((View) holder.c.getValue(), new ACListenerS16S0200000_2(iMUser, holder, 724));
    }
}

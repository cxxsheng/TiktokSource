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
import com.bytedance.im.core.model.Conversation;
import com.facebook.drawee.view.SimpleDraweeView;
import com.ss.android.ugc.aweme.R;
import com.ss.android.ugc.aweme.im.sdk.common.FrescoLoadParams;
import com.ss.android.ugc.aweme.im.sdk.common.ImFrescoHelper;
import com.ss.android.ugc.aweme.im.test.test_constants.ConversationSelectScene;
import com.ss.android.ugc.aweme.im.test.test_pressure.view.viewHolder.TestConversationListVH;
import java.util.ArrayList;
import java.util.List;
import kotlin.jvm.internal.Intrinsics;

/* renamed from: X.0cWi, reason: invalid class name and case insensitive filesystem */
/* loaded from: classes17.dex */
public final class C1019450cWi extends RecyclerView.Adapter<TestConversationListVH> {
    public final FragmentActivity a;
    public final ConversationSelectScene b;
    public final List<Conversation> c;

    @Override // androidx.recyclerview.widget.RecyclerView.Adapter
    public final int getItemViewType(int i) {
        return i;
    }

    @Override // androidx.recyclerview.widget.RecyclerView.Adapter
    public final int getItemCount() {
        return ((ArrayList) this.c).size();
    }

    public C1019450cWi(FragmentActivity fragmentActivity, ConversationSelectScene scene) {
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
        return new TestConversationListVH(viewCom_ss_android_ugc_aweme_lancet_ViewInflateLancet_inflate, this.a, this.b);
    }

    @Override // androidx.recyclerview.widget.RecyclerView.Adapter
    public final void onBindViewHolder(RecyclerView.ViewHolder viewHolder, int i) {
        TestConversationListVH holder = (TestConversationListVH) viewHolder;
        Intrinsics.checkNotNullParameter(holder, "holder");
        Conversation conversation = (Conversation) ((ArrayList) this.c).get(i);
        if (conversation != null) {
            SimpleDraweeView simpleDraweeView = (SimpleDraweeView) holder.a.getValue();
            Intrinsics.checkNotNullExpressionValue(simpleDraweeView, "<get-avatarImgView>(...)");
            C1749930vWu.LIZ(simpleDraweeView, true);
            C1838770xqC.LIZ.getClass();
            String strLIZ = C1835430xko.LIZ(conversation);
            if (strLIZ != null) {
                C555440Ljf c555440Ljf = new C555440Ljf((ImageView) holder.a.getValue());
                c555440Ljf.LIZ("cause_TestConversationListVH");
                FrescoLoadParams frescoLoadParams = c555440Ljf.LIZ;
                frescoLoadParams.LIZLLL = strLIZ;
                ImFrescoHelper.loadFresco(frescoLoadParams);
            }
            ((TextView) holder.b.getValue()).setText(conversation.getCoreInfo().getName());
        }
        GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_jarvis_UserActionLancet_setOnClickListener_com_ss_android_ugc_aweme_lancet_ViewClickLancet_setOnClickListener_com_ss_android_ugc_aweme_lancet_BstHook_setOnClickListener_com_ss_android_ugc_aweme_lancet_AdViewClickLancet_setOnClickListener_com_bytedance_timon_scenecontext_lancet_SceneContextLancet$ViewLancet_setOnClickListener((View) holder.c.getValue(), new ACListenerS16S0200000_2(conversation, holder, 723));
    }
}

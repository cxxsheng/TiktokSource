package X;

import Y.ACListenerS18S0200000_4;
import android.content.Context;
import android.view.LayoutInflater;
import android.view.View;
import android.view.ViewGroup;
import android.widget.ImageView;
import androidx.recyclerview.widget.RecyclerView;
import com.GlobalProxyLancet;
import com.bytedance.lighten.core.Lighten;
import com.bytedance.lighten.core.LightenImageRequestBuilder;
import com.bytedance.memoryx.StringBuilderCache;
import com.ss.android.ugc.aweme.R;
import com.ss.android.ugc.aweme.base.model.UrlModel;
import com.ss.android.ugc.aweme.base.ui.SmartAvatarImageView;
import com.ss.android.ugc.aweme.feed.model.Aweme;
import com.ss.android.ugc.aweme.im.sdk.providedservices.ExternalIMServiceImpl;
import com.ss.android.ugc.aweme.im.sdk.relations.core.active.view.ActiveStatusViewHolderHolder;
import com.ss.android.ugc.aweme.im.service.IIMService;
import com.ss.android.ugc.aweme.im.service.IImUserActiveService;
import com.ss.android.ugc.aweme.im.service.relations.UserActiveFetchScene;
import com.ss.android.ugc.aweme.profile.model.User;
import java.util.ArrayList;
import java.util.List;
import kotlin.Pair;
import kotlin.jvm.internal.Intrinsics;

/* renamed from: X.09BH, reason: invalid class name */
/* loaded from: classes45.dex */
public final class C09BH extends RecyclerView.Adapter<RecyclerView.ViewHolder> {
    public final String a;
    public final Aweme b;
    public final List<C19445810vl> c;
    public Context d;

    @Override // androidx.recyclerview.widget.RecyclerView.Adapter
    public final int getItemCount() {
        return ((ArrayList) this.c).size();
    }

    public C09BH(String enterFrom, Aweme aweme) {
        Intrinsics.checkNotNullParameter(enterFrom, "enterFrom");
        this.a = enterFrom;
        this.b = aweme;
        this.c = new ArrayList();
    }

    @Override // androidx.recyclerview.widget.RecyclerView.Adapter
    public final RecyclerView.ViewHolder onCreateViewHolder(ViewGroup parent, int i) throws Throwable {
        Intrinsics.checkNotNullParameter(parent, "parent");
        View viewCom_ss_android_ugc_aweme_lancet_ViewInflateLancet_inflate = GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ViewInflateLancet_inflate(LayoutInflater.from(parent.getContext()), R.layout.__res_0x7f0d1d7b, parent, false);
        Intrinsics.checkNotNull(viewCom_ss_android_ugc_aweme_lancet_ViewInflateLancet_inflate);
        AnonymousClass0939 anonymousClass0939 = new AnonymousClass0939(viewCom_ss_android_ugc_aweme_lancet_ViewInflateLancet_inflate, this.b, this.a);
        anonymousClass0939.c = this.d;
        return anonymousClass0939;
    }

    @Override // androidx.recyclerview.widget.RecyclerView.Adapter
    public final void onBindViewHolder(RecyclerView.ViewHolder holder, int i) {
        final AnonymousClass0939 anonymousClass0939;
        final User user;
        Object tag;
        UrlModel avatarThumb;
        String uid;
        InterfaceC1082820eAv interfaceC1082820eAv;
        ActiveStatusViewHolderHolder activeStatusViewHolderHolderLJ;
        IImUserActiveService userActiveStatusService;
        Intrinsics.checkNotNullParameter(holder, "holder");
        String uri = null;
        if ((holder instanceof AnonymousClass0939) && (anonymousClass0939 = (AnonymousClass0939) holder) != null) {
            C19445810vl c19445810vl = (C19445810vl) ((ArrayList) this.c).get(i);
            if (c19445810vl != null) {
                user = c19445810vl.LIZIZ;
            } else {
                user = null;
            }
            if (anonymousClass0939.d == null) {
                IIMService iIMServiceCreateIIMServicebyMonsterPlugin = ExternalIMServiceImpl.createIIMServicebyMonsterPlugin(false);
                if (iIMServiceCreateIIMServicebyMonsterPlugin != null && (userActiveStatusService = iIMServiceCreateIIMServicebyMonsterPlugin.getUserActiveStatusService()) != null) {
                    ImageView imageView = anonymousClass0939.f;
                    UserActiveFetchScene userActiveFetchScene = UserActiveFetchScene.COMMENT_MENTION_LIST;
                    Context context = anonymousClass0939.c;
                    if (context == null) {
                        context = anonymousClass0939.itemView.getContext();
                    }
                    activeStatusViewHolderHolderLJ = userActiveStatusService.LJ(imageView, userActiveFetchScene, context);
                } else {
                    activeStatusViewHolderHolderLJ = null;
                }
                anonymousClass0939.d = activeStatusViewHolderHolderLJ;
            }
            if (user != null && (interfaceC1082820eAv = anonymousClass0939.d) != null) {
                interfaceC1082820eAv.LIZIZ(user.getSecUid(), 0, new InterfaceC781030Ude() { // from class: X.09BG
                    @Override // X.InterfaceC781030Ude
                    public final void LIZ(Pair<Boolean, String> pair) {
                        ImageView imageView2;
                        if (user.getFollowStatus() != 2 && (imageView2 = anonymousClass0939.f) != null) {
                            imageView2.setVisibility(8);
                        }
                    }
                });
            }
            SmartAvatarImageView smartAvatarImageView = anonymousClass0939.e;
            if (smartAvatarImageView != null) {
                tag = smartAvatarImageView.getTag(R.id.zxi);
            } else {
                tag = null;
            }
            if (user != null) {
                avatarThumb = user.getAvatarThumb();
            } else {
                avatarThumb = null;
            }
            StringBuilder sb = StringBuilderCache.get();
            if (user != null) {
                uid = user.getUid();
            } else {
                uid = null;
            }
            sb.append(uid);
            sb.append('_');
            if (avatarThumb != null) {
                uri = avatarThumb.getUri();
            }
            sb.append(uri);
            int iHashCode = StringBuilderCache.release(sb).hashCode();
            if (!Intrinsics.areEqual(tag, Integer.valueOf(iHashCode))) {
                LightenImageRequestBuilder lightenImageRequestBuilderLoad = Lighten.load(C2227308hI.LIZ(avatarThumb));
                lightenImageRequestBuilderLoad.into(anonymousClass0939.e);
                lightenImageRequestBuilderLoad.display();
                SmartAvatarImageView smartAvatarImageView2 = anonymousClass0939.e;
                if (smartAvatarImageView2 != null) {
                    smartAvatarImageView2.setTag(R.id.zxi, Integer.valueOf(iHashCode));
                }
            }
            GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_jarvis_UserActionLancet_setOnClickListener_com_ss_android_ugc_aweme_lancet_ViewClickLancet_setOnClickListener_com_ss_android_ugc_aweme_lancet_BstHook_setOnClickListener_com_ss_android_ugc_aweme_lancet_AdViewClickLancet_setOnClickListener_com_bytedance_timon_scenecontext_lancet_SceneContextLancet$ViewLancet_setOnClickListener(anonymousClass0939.itemView, new ACListenerS18S0200000_4(anonymousClass0939, user, 209));
        }
    }
}

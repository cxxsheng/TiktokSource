package X;

import Y.ACListenerS1S0201000_2;
import Y.ACListenerS7S0101000_2;
import android.content.Context;
import android.view.LayoutInflater;
import android.view.View;
import android.view.ViewGroup;
import android.widget.ImageView;
import androidx.recyclerview.widget.RecyclerView;
import com.GlobalProxyLancet;
import com.bytedance.android.ec.host.api.ui.xelement.IECGiftListView;
import com.bytedance.commerce.base.dimens.DimensUtilKt;
import com.bytedance.ies.dmt.ui.widget.DmtTextView;
import com.bytedance.lighten.loader.SmartCircleImageView;
import com.ss.android.ugc.aweme.R;
import com.ss.android.ugc.aweme.base.FrescoHelper;
import com.ss.android.ugc.aweme.base.model.UrlModel;
import com.ss.android.ugc.aweme.commerce.sdk.hybrid.xelement.ecomgiftlist.ECVideoBoxForGiftList;
import com.ss.android.ugc.aweme.feed.model.Aweme;
import com.ss.android.ugc.aweme.feed.model.Video;
import com.ss.android.ugc.aweme.profile.model.User;
import com.ss.android.ugc.aweme.views.MentionTextView;
import java.util.ArrayList;
import java.util.List;
import kotlin.NoWhenBranchMatchedException;
import kotlin.Unit;
import kotlin.jvm.functions.Function3;
import kotlin.jvm.internal.Intrinsics;

/* renamed from: X.144S, reason: invalid class name */
/* loaded from: classes36.dex */
public final class C144S extends RecyclerView.Adapter<RecyclerView.ViewHolder> {
    public IECGiftListView.VideoSize a;
    public List<C05JL> b = new ArrayList();
    public List<? extends Aweme> c = new ArrayList();
    public long d;

    @Override // androidx.recyclerview.widget.RecyclerView.Adapter
    public final int getItemCount() {
        return this.b.size();
    }

    @Override // androidx.recyclerview.widget.RecyclerView.Adapter
    public final int getItemViewType(int i) {
        return this.b.get(i).LIZ;
    }

    @Override // androidx.recyclerview.widget.RecyclerView.Adapter
    public final void onViewRecycled(RecyclerView.ViewHolder holder) {
        Intrinsics.checkNotNullParameter(holder, "holder");
        if (holder.getItemViewType() == 0) {
            ECVideoBoxForGiftList eCVideoBoxForGiftList = ((C144T) holder).b;
            eCVideoBoxForGiftList.destroy();
            C144F c144f = eCVideoBoxForGiftList.H;
            if (c144f != null) {
                c144f.a.remove(eCVideoBoxForGiftList);
            }
        }
        super.onViewRecycled(holder);
    }

    @Override // androidx.recyclerview.widget.RecyclerView.Adapter
    public final RecyclerView.ViewHolder onCreateViewHolder(ViewGroup parent, int i) throws Throwable {
        Intrinsics.checkNotNullParameter(parent, "parent");
        if (i == 0) {
            View viewCom_ss_android_ugc_aweme_lancet_ViewInflateLancet_inflate = GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ViewInflateLancet_inflate(LayoutInflater.from(parent.getContext()), R.layout.__res_0x7f0d076b, parent, false);
            Intrinsics.checkNotNull(viewCom_ss_android_ugc_aweme_lancet_ViewInflateLancet_inflate);
            return new C144T(viewCom_ss_android_ugc_aweme_lancet_ViewInflateLancet_inflate);
        }
        View viewCom_ss_android_ugc_aweme_lancet_ViewInflateLancet_inflate2 = GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ViewInflateLancet_inflate(LayoutInflater.from(parent.getContext()), R.layout.__res_0x7f0d076a, parent, false);
        Intrinsics.checkNotNull(viewCom_ss_android_ugc_aweme_lancet_ViewInflateLancet_inflate2);
        return new C144U(viewCom_ss_android_ugc_aweme_lancet_ViewInflateLancet_inflate2);
    }

    @Override // androidx.recyclerview.widget.RecyclerView.Adapter
    public final void onBindViewHolder(RecyclerView.ViewHolder holder, int i) {
        String aid;
        UrlModel avatarThumb;
        User author;
        User author2;
        String desc;
        String aid2;
        UrlModel originCover;
        Video video;
        String aid3;
        String aid4;
        Intrinsics.checkNotNullParameter(holder, "holder");
        if (holder.getItemViewType() == 0) {
            C144T c144t = (C144T) holder;
            c144t.b.setPosition(i);
            String str = c144t.a;
            Aweme aweme = this.b.get(i).LIZLLL;
            String nickname = null;
            if (aweme != null) {
                aid = aweme.getAid();
            } else {
                aid = null;
            }
            String str2 = "";
            int i2 = 0;
            if (!Intrinsics.areEqual(str, aid)) {
                Aweme aweme2 = this.b.get(i).LIZLLL;
                if (aweme2 == null || (aid2 = aweme2.getAid()) == null) {
                    aid2 = "";
                }
                c144t.a = aid2;
                ECVideoBoxForGiftList eCVideoBoxForGiftList = c144t.b;
                Aweme aweme3 = this.b.get(i).LIZLLL;
                List<? extends Aweme> awemeList = this.c;
                eCVideoBoxForGiftList.getClass();
                Intrinsics.checkNotNullParameter(awemeList, "awemeList");
                if (eCVideoBoxForGiftList.b == null) {
                    Aweme aweme4 = eCVideoBoxForGiftList.c;
                    if (aweme4 != null) {
                        aid3 = aweme4.getAid();
                    } else {
                        aid3 = null;
                    }
                    if (aweme3 != null) {
                        aid4 = aweme3.getAid();
                    } else {
                        aid4 = null;
                    }
                    if (!Intrinsics.areEqual(aid3, aid4)) {
                        eCVideoBoxForGiftList.n = true;
                        eCVideoBoxForGiftList.a = true;
                    }
                }
                eCVideoBoxForGiftList.c = aweme3;
                eCVideoBoxForGiftList.d = awemeList;
                eCVideoBoxForGiftList.u.setAweme(aweme3);
                eCVideoBoxForGiftList.setObjectFit("contain");
                eCVideoBoxForGiftList.setMuted(true);
                Aweme aweme5 = this.b.get(i).LIZLLL;
                if (aweme5 != null && (video = aweme5.getVideo()) != null) {
                    originCover = video.getOriginCover();
                } else {
                    originCover = null;
                }
                eCVideoBoxForGiftList.setPosterUrlModel(originCover);
                eCVideoBoxForGiftList.setAutoPlay(false);
                eCVideoBoxForGiftList.setLoop(true);
                IECGiftListView.VideoSize videoSize = this.a;
                if (videoSize != null) {
                    ViewGroup.LayoutParams layoutParams = c144t.h.getLayoutParams();
                    Context context = holder.itemView.getContext();
                    Intrinsics.checkNotNullExpressionValue(context, "getContext(...)");
                    layoutParams.width = DimensUtilKt.dp2Px(context, videoSize.getWidth());
                    ViewGroup.LayoutParams layoutParams2 = c144t.h.getLayoutParams();
                    Context context2 = holder.itemView.getContext();
                    Intrinsics.checkNotNullExpressionValue(context2, "getContext(...)");
                    layoutParams2.height = DimensUtilKt.dp2Px(context2, videoSize.getHeight());
                }
                eCVideoBoxForGiftList.onPropsUpdateOnce();
                GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_jarvis_UserActionLancet_setOnClickListener_com_ss_android_ugc_aweme_lancet_ViewClickLancet_setOnClickListener_com_ss_android_ugc_aweme_lancet_BstHook_setOnClickListener_com_ss_android_ugc_aweme_lancet_AdViewClickLancet_setOnClickListener_com_bytedance_timon_scenecontext_lancet_SceneContextLancet$ViewLancet_setOnClickListener(eCVideoBoxForGiftList, new ACListenerS1S0201000_2(i, this, eCVideoBoxForGiftList, 13));
                Function3<Integer, String, Integer, Unit> function3 = this.b.get(i).LJII;
                if (function3 != null) {
                    eCVideoBoxForGiftList.setOnVideoScrollListener(function3);
                }
                C144F c144f = C144E.LIZ;
                eCVideoBoxForGiftList.H = c144f;
                if (c144f != null) {
                    c144f.a.add(eCVideoBoxForGiftList);
                }
            }
            MentionTextView mentionTextView = c144t.e;
            Aweme aweme6 = this.b.get(i).LIZLLL;
            if (aweme6 != null && (desc = aweme6.getDesc()) != null) {
                str2 = desc;
            }
            mentionTextView.setText(str2);
            SmartCircleImageView smartCircleImageView = c144t.c;
            Aweme aweme7 = this.b.get(i).LIZLLL;
            if (aweme7 != null && (author2 = aweme7.getAuthor()) != null) {
                avatarThumb = author2.getAvatarThumb();
            } else {
                avatarThumb = null;
            }
            FrescoHelper.LIZJ(smartCircleImageView, avatarThumb);
            DmtTextView dmtTextView = c144t.d;
            Aweme aweme8 = this.b.get(i).LIZLLL;
            if (aweme8 != null && (author = aweme8.getAuthor()) != null) {
                nickname = author.getNickname();
            }
            dmtTextView.setText(nickname);
            ImageView imageView = c144t.f;
            boolean z = this.b.get(i).LJ;
            if (!z) {
                if (!z) {
                    i2 = 8;
                } else {
                    throw new NoWhenBranchMatchedException();
                }
            }
            imageView.setVisibility(i2);
            GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_jarvis_UserActionLancet_setOnClickListener_com_ss_android_ugc_aweme_lancet_ViewClickLancet_setOnClickListener_com_ss_android_ugc_aweme_lancet_BstHook_setOnClickListener_com_ss_android_ugc_aweme_lancet_AdViewClickLancet_setOnClickListener_com_bytedance_timon_scenecontext_lancet_SceneContextLancet$ViewLancet_setOnClickListener(c144t.g, new ACListenerS7S0101000_2(i, this, 15));
            return;
        }
        IECGiftListView.VideoSize videoSize2 = this.a;
        if (videoSize2 != null) {
            C144U c144u = (C144U) holder;
            ViewGroup.LayoutParams layoutParams3 = c144u.b.getLayoutParams();
            Context context3 = holder.itemView.getContext();
            Intrinsics.checkNotNullExpressionValue(context3, "getContext(...)");
            layoutParams3.width = DimensUtilKt.dp2Px(context3, videoSize2.getWidth());
            ViewGroup.LayoutParams layoutParams4 = c144u.b.getLayoutParams();
            Context context4 = holder.itemView.getContext();
            Intrinsics.checkNotNullExpressionValue(context4, "getContext(...)");
            layoutParams4.height = DimensUtilKt.dp2Px(context4, videoSize2.getHeight());
        }
        C144U c144u2 = (C144U) holder;
        FrescoHelper.LJIIJJI(this.b.get(i).LIZJ, c144u2.a);
        GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_jarvis_UserActionLancet_setOnClickListener_com_ss_android_ugc_aweme_lancet_ViewClickLancet_setOnClickListener_com_ss_android_ugc_aweme_lancet_BstHook_setOnClickListener_com_ss_android_ugc_aweme_lancet_AdViewClickLancet_setOnClickListener_com_bytedance_timon_scenecontext_lancet_SceneContextLancet$ViewLancet_setOnClickListener(c144u2.a, new ACListenerS1S0201000_2(i, this, holder, 14));
    }

    @Override // androidx.recyclerview.widget.RecyclerView.Adapter
    public final void onBindViewHolder(RecyclerView.ViewHolder holder, int i, List<Object> payloads) {
        int i2;
        Intrinsics.checkNotNullParameter(holder, "holder");
        Intrinsics.checkNotNullParameter(payloads, "payloads");
        if (payloads.isEmpty()) {
            onBindViewHolder(holder, i);
            return;
        }
        if (holder.getItemViewType() != 0 || !payloads.contains("click")) {
            return;
        }
        ImageView imageView = ((C144T) holder).f;
        boolean z = this.b.get(i).LJ;
        if (z) {
            i2 = 0;
        } else if (!z) {
            i2 = 8;
        } else {
            throw new NoWhenBranchMatchedException();
        }
        imageView.setVisibility(i2);
    }
}

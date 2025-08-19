package X;

import Y.ACListenerS19S0201000_43;
import Y.AObjectS180S0100000_43;
import Y.ASListenerS31S0100000_43;
import android.text.TextUtils;
import android.view.LayoutInflater;
import android.view.View;
import android.view.ViewGroup;
import android.widget.TextView;
import androidx.lifecycle.Lifecycle;
import androidx.lifecycle.LifecycleOwner;
import androidx.lifecycle.MediatorLiveData;
import androidx.recyclerview.widget.RecyclerView;
import com.GlobalProxyLancet;
import com.bytedance.android.live.api.IImageModel;
import com.bytedance.android.live.base.model.user.IBaseUser;
import com.bytedance.android.live.core.tetris.widgets.LiveRecyclableWidget;
import com.bytedance.android.live.core.utils.ImageLoader;
import com.bytedance.android.live.core.widget.HSImageView;
import com.bytedance.android.live.revenue.core.scope.RevenueGlobalScope;
import com.bytedance.android.live.revlink.impl.model.BizType;
import com.bytedance.android.live.revlink.impl.pk.service.IPKLinkBizDataService;
import com.bytedance.android.live.revlink.impl.pk.ui.PkItemExposeRecyclerView;
import com.bytedance.android.live.revlink.impl.pk.utils.SearchSourceFlag;
import com.bytedance.android.livesdk.chatroom.ui.SSLinearLayoutManager;
import com.bytedance.android.livesdk.chatroom.utils.LiveImageUtils;
import com.bytedance.android.livesdk.link.model.IAnchorLinkUser;
import com.bytedance.android.livesdk.link.model.IBattleActivityPKConfig;
import com.bytedance.android.livesdk.link.model.IBattleActivityUser;
import com.bytedance.android.livesdk.link.model.IBattleRivalTag;
import com.bytedance.android.livesdk.link.model.IClientAttachedInfo;
import com.bytedance.android.livesdk.link.model.ILinkedUserInfo;
import com.bytedance.android.livesdk.link.model.ILinkerInfo;
import com.bytedance.android.livesdk.link.model.IRivalExtraInfo;
import com.bytedance.android.livesdk.link.model.IRivalsSearchAnchorInfo;
import com.bytedance.android.livesdk.revenue.log.LogCommon;
import com.bytedance.android.livesdkapi.depend.model.live.IRoom;
import com.bytedance.android.scope.ScopeManager;
import com.bytedance.common.utility.StringUtils;
import com.bytedance.ies.sdk.widgets.DataCenter;
import com.bytedance.ies.sdk.widgets.NextLiveData;
import com.facebook.drawee.backends.pipeline.Fresco;
import com.facebook.drawee.backends.pipeline.PipelineDraweeControllerBuilder;
import com.facebook.drawee.controller.AbstractDraweeController;
import com.ss.android.ugc.aweme.R;
import com.ss.android.ugc.aweme.im.business.mediaselectpage.sender.abtest.IMPicInlineSdkPayload;
import java.util.ArrayList;
import java.util.HashMap;
import java.util.Iterator;
import java.util.LinkedList;
import java.util.List;
import java.util.Map;
import kotlin.jvm.internal.Intrinsics;
import org.json.JSONException;

/* renamed from: X.176f, reason: invalid class name and case insensitive filesystem */
/* loaded from: classes39.dex */
public final class C210170176f extends LiveRecyclableWidget implements AnonymousClass1782 {
    public final AnonymousClass1765 a;
    public final String b;
    public final SearchSourceFlag c;
    public PkItemExposeRecyclerView d;
    public AnonymousClass1792 e;
    public C849740XEz f;
    public LinkedList<Object> g;

    @Override // com.bytedance.ies.sdk.widgets.Widget
    public final int getLayoutId() {
        return R.layout.__res_0x7f0d3e99;
    }

    @Override // com.bytedance.android.live.core.tetris.widgets.LiveRecyclableWidget, com.bytedance.android.live.core.tetris.widgets.LiveWidget, com.bytedance.livesdk.preview.merge.AbsMergeWidget, X.AbstractC925760a5b, com.bytedance.ies.sdk.widgets.Widget, androidx.lifecycle.LifecycleEventObserver
    public final void onStateChanged(LifecycleOwner lifecycleOwner, Lifecycle.Event event) {
        super.onStateChanged(lifecycleOwner, event);
    }

    @Override // com.bytedance.android.live.core.tetris.widgets.LiveRecyclableWidget
    public final void onUnload() {
        this.a.LJIIIIZZ(this);
    }

    @Override // com.bytedance.android.live.core.tetris.widgets.LiveRecyclableWidget
    public final void onLoad(Object[] objArr) {
        this.a.LJIILLIIL.observe(this, new AObjectS180S0100000_43(this, (MediatorLiveData<Integer>) 74));
        this.a.LJI.observe(this, new AObjectS180S0100000_43(this, (MediatorLiveData<Integer>) 75));
        this.a.LJIIZILJ.observe(this, new AObjectS180S0100000_43(this, (MediatorLiveData<Integer>) 76));
        this.a.LJIIIIZZ.observe(this, new AObjectS180S0100000_43(this, (MediatorLiveData<Integer>) 78));
    }

    @Override // com.bytedance.android.live.core.tetris.widgets.LiveRecyclableWidget
    public final void onInit(Object[] objArr) {
        View viewFindViewById = findViewById(R.id.list);
        Intrinsics.checkNotNullExpressionValue(viewFindViewById, "findViewById(...)");
        this.d = (PkItemExposeRecyclerView) viewFindViewById;
        this.e = new AnonymousClass1792();
        this.f = new C849740XEz();
        this.g = new LinkedList<>();
        C849740XEz c849740XEz = this.f;
        PkItemExposeRecyclerView pkItemExposeRecyclerView = null;
        if (c849740XEz == null) {
            Intrinsics.throwUninitializedPropertyAccessException("mAdapter");
            c849740XEz = null;
        }
        final AnonymousClass1792 anonymousClass1792 = this.e;
        if (anonymousClass1792 == null) {
            Intrinsics.throwUninitializedPropertyAccessException("mInviteListMonitor");
            anonymousClass1792 = null;
        }
        final DataCenter dataCenter = this.dataCenter;
        Intrinsics.checkNotNullExpressionValue(dataCenter, "dataCenter");
        c849740XEz.LLLLJI(C177I.class, new C0XF0<C177I, C210211177u>(anonymousClass1792, this, dataCenter) { // from class: X.177t
            public final AnonymousClass1792 b;
            public final AnonymousClass1782 c;
            public final DataCenter d;

            @Override // X.C0XF0
            public final void LJI(RecyclerView.ViewHolder viewHolder) {
                C210211177u holder = (C210211177u) viewHolder;
                Intrinsics.checkNotNullParameter(holder, "holder");
                holder.n.c = 0;
            }

            @Override // X.C0XF0
            public final RecyclerView.ViewHolder LIZLLL(LayoutInflater inflater, ViewGroup parent) throws Throwable {
                Intrinsics.checkNotNullParameter(inflater, "inflater");
                Intrinsics.checkNotNullParameter(parent, "parent");
                View viewCom_ss_android_ugc_aweme_lancet_ViewInflateLancet_inflate = GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ViewInflateLancet_inflate(inflater, R.layout.__res_0x7f0d3d0d, parent, false);
                Intrinsics.checkNotNullExpressionValue(viewCom_ss_android_ugc_aweme_lancet_ViewInflateLancet_inflate, "inflate(...)");
                return new C210211177u(viewCom_ss_android_ugc_aweme_lancet_ViewInflateLancet_inflate, this.c, this.d);
            }

            @Override // X.C0XF0
            public final void LIZIZ(RecyclerView.ViewHolder viewHolder, C177I c177i) throws JSONException {
                boolean z;
                InterfaceC20872216fF interfaceC20872216fFLJJII;
                InterfaceC20941316qO linkUserCenter;
                IAnchorLinkUser next;
                IBaseUser user;
                IImageModel inviteButtonImage;
                IImageModel inviteButtonImage2;
                List<String> urls;
                List<String> urls2;
                C210211177u holder = (C210211177u) viewHolder;
                C177I item = c177i;
                Intrinsics.checkNotNullParameter(holder, "holder");
                Intrinsics.checkNotNullParameter(item, "item");
                IRivalsSearchAnchorInfo iRivalsSearchAnchorInfo = item.LIZ;
                String activityName = item.LIZIZ;
                IBattleActivityPKConfig iBattleActivityPKConfig = item.LIZJ;
                holder.getClass();
                Intrinsics.checkNotNullParameter(activityName, "activityName");
                if (iRivalsSearchAnchorInfo != null) {
                    holder.f4396m = 5;
                    holder.o = iRivalsSearchAnchorInfo;
                    holder.p = false;
                    holder.q = 0;
                    LiveImageUtils.LJJ(holder.b, iRivalsSearchAnchorInfo.getAvatarThumb(), holder.b.getWidth(), holder.b.getHeight(), R.drawable.__res_0x7f086941);
                    holder.f.setText(iRivalsSearchAnchorInfo.getNickName());
                    if (C1641000shD.LIZ()) {
                        holder.g.setText(C1621630sBy.LJJIIJ(R.string.__res_0x7f11aaf3, iRivalsSearchAnchorInfo.getDisplayId()));
                        holder.g.setVisibility(0);
                    } else {
                        holder.g.setVisibility(8);
                    }
                    holder.h.setText(C1621630sBy.LJJIIJ(R.string.__res_0x7f11aaf4, C1478810oTc.LIZLLL(iRivalsSearchAnchorInfo.getFansNum(), "w")));
                    if (iRivalsSearchAnchorInfo.getRoomId() != 0) {
                        holder.d.setVisibility(0);
                        holder.e.setVisibility(0);
                        PipelineDraweeControllerBuilder pipelineDraweeControllerBuilderNewDraweeControllerBuilder = Fresco.newDraweeControllerBuilder();
                        pipelineDraweeControllerBuilderNewDraweeControllerBuilder.setUri("https://lf1-webcastcdn-tos.douyinstatic.com/obj/live-android/ttlive_item_rank_top_on_going_hd.webp");
                        pipelineDraweeControllerBuilderNewDraweeControllerBuilder.setAutoPlayAnimations(true);
                        AbstractDraweeController abstractDraweeControllerBuild = pipelineDraweeControllerBuilderNewDraweeControllerBuilder.build();
                        Intrinsics.checkNotNullExpressionValue(abstractDraweeControllerBuild, "build(...)");
                        holder.e.setController(abstractDraweeControllerBuild);
                        holder.c.setVisibility(8);
                    } else if (!StringUtils.isEmpty(iRivalsSearchAnchorInfo.getCustomVerify())) {
                        holder.d.setVisibility(8);
                        holder.e.setVisibility(8);
                        holder.c.setVisibility(0);
                    } else {
                        holder.d.setVisibility(8);
                        holder.e.setVisibility(8);
                        holder.c.setVisibility(8);
                    }
                    if (holder.h2(iRivalsSearchAnchorInfo.getUserId())) {
                        holder.j.setImageResource(R.drawable.__res_0x7f086432);
                        holder.k.setText(R.string.__res_0x7f118edd);
                        holder.k.setTextColor(GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ColorLancet_parseColor("#161823"));
                    } else {
                        holder.j.setImageResource(R.drawable.__res_0x7f08633b);
                        holder.k.setText(R.string.__res_0x7f11a35e);
                        holder.k.setTextColor(GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ColorLancet_parseColor("#ffffff"));
                    }
                    if (iRivalsSearchAnchorInfo.getRoomId() == 0) {
                        holder.i.setVisibility(4);
                        holder.l.setText(R.string.__res_0x7f119c7d);
                        holder.l.setVisibility(0);
                    } else if (iRivalsSearchAnchorInfo.getLinkStatus() != 2 && iRivalsSearchAnchorInfo.getLinkStatus() != 1) {
                        holder.i.setVisibility(0);
                        holder.i.setAlpha(1.0f);
                        holder.l.setVisibility(8);
                        holder.p = true;
                    } else {
                        holder.i.setVisibility(0);
                        holder.i.setAlpha(0.5f);
                        holder.l.setVisibility(8);
                    }
                    if (TextUtils.equals(C1639270seQ.LIZ(((C17PT) C1486680ogJ.LIZ(C17PT.class)).getCurrentUser()), iRivalsSearchAnchorInfo.getUserId())) {
                        holder.i.setVisibility(8);
                        holder.l.setText(R.string.__res_0x7f119c7c);
                        holder.l.setVisibility(0);
                    }
                    ViewGroup.LayoutParams layoutParams = holder.i.getLayoutParams();
                    layoutParams.width = C1621630sBy.LIZJ(64.0f);
                    GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ViewInflateLancet_setLayoutParams(holder.i, layoutParams);
                    ArrayList arrayList = new ArrayList();
                    if (activityName.length() == 0) {
                        z = true;
                    } else {
                        z = false;
                    }
                    String str = null;
                    if (!z && iRivalsSearchAnchorInfo.getActivityUser() != null) {
                        IBattleActivityUser activityUser = iRivalsSearchAnchorInfo.getActivityUser();
                        Intrinsics.checkNotNull(activityUser);
                        List<IBattleRivalTag> labelList = activityUser.getLabelList();
                        Intrinsics.checkNotNull(labelList);
                        arrayList.addAll(labelList);
                        IBattleActivityUser activityUser2 = iRivalsSearchAnchorInfo.getActivityUser();
                        Intrinsics.checkNotNull(activityUser2);
                        if (activityUser2.isValid() && iRivalsSearchAnchorInfo.getRoomId() == 0) {
                            holder.i.setVisibility(4);
                            holder.l.setText(R.string.__res_0x7f119c7d);
                            holder.l.setVisibility(0);
                        } else {
                            IBattleActivityUser activityUser3 = iRivalsSearchAnchorInfo.getActivityUser();
                            Intrinsics.checkNotNull(activityUser3);
                            if (activityUser3.isValid() && iRivalsSearchAnchorInfo.getRoomId() != 0) {
                                holder.i.setVisibility(0);
                                if (iBattleActivityPKConfig != null) {
                                    if (iBattleActivityPKConfig.getInviteButtonText().length() != 0) {
                                        ViewGroup.LayoutParams layoutParams2 = holder.i.getLayoutParams();
                                        layoutParams2.width = C1621630sBy.LIZJ(80.0f);
                                        GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ViewInflateLancet_setLayoutParams(holder.i, layoutParams2);
                                        holder.k.setText(iBattleActivityPKConfig.getInviteButtonText());
                                    }
                                    if (iBattleActivityPKConfig.getInviteButtonImage() != null && (inviteButtonImage = iBattleActivityPKConfig.getInviteButtonImage()) != null && inviteButtonImage.getUrls() != null && (inviteButtonImage2 = iBattleActivityPKConfig.getInviteButtonImage()) != null && (urls = inviteButtonImage2.getUrls()) != null && (!urls.isEmpty())) {
                                        HSImageView hSImageView = holder.j;
                                        IImageModel inviteButtonImage3 = iBattleActivityPKConfig.getInviteButtonImage();
                                        if (inviteButtonImage3 != null && (urls2 = inviteButtonImage3.getUrls()) != null) {
                                            str = urls2.get(0);
                                        }
                                        ImageLoader.LJIIJ(hSImageView, str);
                                    }
                                    holder.p = true;
                                }
                            } else {
                                holder.i.setVisibility(4);
                                holder.l.setVisibility(0);
                                TextView textView = holder.l;
                                IBattleActivityUser activityUser4 = iRivalsSearchAnchorInfo.getActivityUser();
                                Intrinsics.checkNotNull(activityUser4);
                                textView.setText(activityUser4.getReasonMessage());
                            }
                        }
                    }
                    if (C20901916k2.LJJII() != null && (interfaceC20872216fFLJJII = C20901916k2.LJJII()) != null && interfaceC20872216fFLJJII.getLinkUserCenter() != null) {
                        InterfaceC20872216fF interfaceC20872216fFLJJII2 = C20901916k2.LJJII();
                        if (interfaceC20872216fFLJJII2 != null && (linkUserCenter = interfaceC20872216fFLJJII2.getLinkUserCenter()) != null) {
                            List<IAnchorLinkUser> listLLILZIL = linkUserCenter.LLILZIL();
                            String userId = iRivalsSearchAnchorInfo.getUserId();
                            if (listLLILZIL != null) {
                                Iterator<IAnchorLinkUser> it = listLLILZIL.iterator();
                                while (true) {
                                    if (!it.hasNext() || (user = (next = it.next()).getUser()) == null) {
                                        break;
                                    }
                                    if (TextUtils.equals(C1639270seQ.LIZ(user), userId)) {
                                        if (next.getStatus() == 2) {
                                            holder.i.setVisibility(4);
                                            holder.l.setVisibility(0);
                                            holder.l.setText(R.string.__res_0x7f118ed5);
                                        } else if (next.getStatus() == 1 && !holder.h2(iRivalsSearchAnchorInfo.getUserId())) {
                                            holder.i.setVisibility(4);
                                            holder.l.setVisibility(0);
                                            holder.l.setText(R.string.__res_0x7f118f35);
                                        }
                                    }
                                }
                            }
                            List<IBattleRivalTag> tags = iRivalsSearchAnchorInfo.getTags();
                            Intrinsics.checkNotNull(tags);
                            arrayList.addAll(tags);
                            holder.n.setOldTag(true);
                            holder.n.LJ(arrayList, null, 9, "", false);
                            GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_jarvis_UserActionLancet_setOnClickListener_com_ss_android_ugc_aweme_lancet_ViewClickLancet_setOnClickListener_com_ss_android_ugc_aweme_lancet_AdViewClickLancet_setOnClickListener_com_bytedance_timon_scenecontext_lancet_SceneContextLancet$ViewLancet_setOnClickListener(holder.i, new ACListenerS19S0201000_43(holder, iRivalsSearchAnchorInfo, 2));
                        }
                    } else {
                        List<IBattleRivalTag> tags2 = iRivalsSearchAnchorInfo.getTags();
                        Intrinsics.checkNotNull(tags2);
                        arrayList.addAll(tags2);
                        holder.n.setOldTag(true);
                        holder.n.LJ(arrayList, null, 9, "", false);
                        GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_jarvis_UserActionLancet_setOnClickListener_com_ss_android_ugc_aweme_lancet_ViewClickLancet_setOnClickListener_com_ss_android_ugc_aweme_lancet_AdViewClickLancet_setOnClickListener_com_bytedance_timon_scenecontext_lancet_SceneContextLancet$ViewLancet_setOnClickListener(holder.i, new ACListenerS19S0201000_43(holder, iRivalsSearchAnchorInfo, 2));
                    }
                }
                AnonymousClass1792 anonymousClass17922 = this.b;
                if (anonymousClass17922 != null) {
                    anonymousClass17922.LIZIZ();
                }
            }

            {
                Intrinsics.checkNotNullParameter(this, "mListener");
                Intrinsics.checkNotNullParameter(dataCenter, "dataCenter");
                this.b = anonymousClass1792;
                this.c = this;
                this.d = dataCenter;
            }
        });
        C849740XEz c849740XEz2 = this.f;
        if (c849740XEz2 == null) {
            Intrinsics.throwUninitializedPropertyAccessException("mAdapter");
            c849740XEz2 = null;
        }
        final AnonymousClass1792 anonymousClass17922 = this.e;
        if (anonymousClass17922 == null) {
            Intrinsics.throwUninitializedPropertyAccessException("mInviteListMonitor");
            anonymousClass17922 = null;
        }
        final DataCenter dataCenter2 = this.dataCenter;
        Intrinsics.checkNotNullExpressionValue(dataCenter2, "dataCenter");
        final SearchSourceFlag searchSourceFlag = this.c;
        c849740XEz2.LLLLJI(C177V.class, new C0XF0<C177V, C210203177m>(anonymousClass17922, this, dataCenter2, searchSourceFlag) { // from class: X.177l
            public final AnonymousClass1792 b;
            public final AnonymousClass1782 c;
            public final DataCenter d;
            public final SearchSourceFlag e;

            @Override // X.C0XF0
            public final void LJI(RecyclerView.ViewHolder viewHolder) {
                C210203177m holder = (C210203177m) viewHolder;
                Intrinsics.checkNotNullParameter(holder, "holder");
                holder.o.c = 0;
            }

            @Override // X.C0XF0
            public final RecyclerView.ViewHolder LIZLLL(LayoutInflater inflater, ViewGroup parent) throws Throwable {
                Intrinsics.checkNotNullParameter(inflater, "inflater");
                Intrinsics.checkNotNullParameter(parent, "parent");
                View viewCom_ss_android_ugc_aweme_lancet_ViewInflateLancet_inflate = GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ViewInflateLancet_inflate(inflater, R.layout.__res_0x7f0d3ceb, parent, false);
                Intrinsics.checkNotNullExpressionValue(viewCom_ss_android_ugc_aweme_lancet_ViewInflateLancet_inflate, "inflate(...)");
                return new C210203177m(viewCom_ss_android_ugc_aweme_lancet_ViewInflateLancet_inflate, this.c, this.d);
            }

            /* JADX WARN: Removed duplicated region for block: B:101:0x0392  */
            /* JADX WARN: Removed duplicated region for block: B:145:0x0532  */
            /* JADX WARN: Removed duplicated region for block: B:152:0x0585  */
            /* JADX WARN: Removed duplicated region for block: B:43:0x019e  */
            /* JADX WARN: Removed duplicated region for block: B:65:0x0251  */
            /* JADX WARN: Removed duplicated region for block: B:69:0x025d  */
            /* JADX WARN: Removed duplicated region for block: B:72:0x02ce  */
            /* JADX WARN: Removed duplicated region for block: B:79:0x030d  */
            @Override // X.C0XF0
            /*
                Code decompiled incorrectly, please refer to instructions dump.
                To view partially-correct add '--show-bad-code' argument
            */
            public final void LIZIZ(androidx.recyclerview.widget.RecyclerView.ViewHolder r26, X.C177V r27) throws org.json.JSONException {
                /*
                    Method dump skipped, instructions count: 1517
                    To view this dump add '--comments-level debug' option
                */
                throw new UnsupportedOperationException("Method not decompiled: X.C210202177l.LIZIZ(androidx.recyclerview.widget.RecyclerView$ViewHolder, java.lang.Object):void");
            }

            {
                Intrinsics.checkNotNullParameter(this, "mListener");
                Intrinsics.checkNotNullParameter(dataCenter2, "dataCenter");
                Intrinsics.checkNotNullParameter(searchSourceFlag, "searchSourceFlag");
                this.b = anonymousClass17922;
                this.c = this;
                this.d = dataCenter2;
                this.e = searchSourceFlag;
            }
        });
        C849740XEz c849740XEz3 = this.f;
        if (c849740XEz3 == null) {
            Intrinsics.throwUninitializedPropertyAccessException("mAdapter");
            c849740XEz3 = null;
        }
        c849740XEz3.LLLLJI(C210196177f.class, new C0XF0<C210196177f, C177Z>() { // from class: X.176v
            @Override // X.C0XF0
            public final RecyclerView.ViewHolder LIZLLL(LayoutInflater inflater, ViewGroup parent) {
                Intrinsics.checkNotNullParameter(inflater, "inflater");
                Intrinsics.checkNotNullParameter(parent, "parent");
                return new C177Z(GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ViewInflateLancet_inflate(inflater, R.layout.__res_0x7f0d3d0e, parent, false));
            }

            @Override // X.C0XF0
            public final void LIZIZ(RecyclerView.ViewHolder viewHolder, C210196177f c210196177f) {
                C177Z holder = (C177Z) viewHolder;
                C210196177f item = c210196177f;
                Intrinsics.checkNotNullParameter(holder, "holder");
                Intrinsics.checkNotNullParameter(item, "item");
                int i = item.LIZ;
                if (i == 0) {
                    holder.a.setText(R.string.__res_0x7f11aaf6);
                } else if (i == 1) {
                    holder.a.setText(R.string.__res_0x7f11aaf8);
                } else {
                    holder.getClass();
                }
            }
        });
        PkItemExposeRecyclerView pkItemExposeRecyclerView2 = this.d;
        if (pkItemExposeRecyclerView2 == null) {
            Intrinsics.throwUninitializedPropertyAccessException("mListView");
            pkItemExposeRecyclerView2 = null;
        }
        pkItemExposeRecyclerView2.setInviteIconPanelType("search");
        PkItemExposeRecyclerView pkItemExposeRecyclerView3 = this.d;
        if (pkItemExposeRecyclerView3 == null) {
            Intrinsics.throwUninitializedPropertyAccessException("mListView");
            pkItemExposeRecyclerView3 = null;
        }
        C849740XEz c849740XEz4 = this.f;
        if (c849740XEz4 == null) {
            Intrinsics.throwUninitializedPropertyAccessException("mAdapter");
            c849740XEz4 = null;
        }
        pkItemExposeRecyclerView3.setAdapter(c849740XEz4);
        PkItemExposeRecyclerView pkItemExposeRecyclerView4 = this.d;
        if (pkItemExposeRecyclerView4 == null) {
            Intrinsics.throwUninitializedPropertyAccessException("mListView");
            pkItemExposeRecyclerView4 = null;
        }
        pkItemExposeRecyclerView4.setLayoutManager(new SSLinearLayoutManager(this.context, 1));
        PkItemExposeRecyclerView pkItemExposeRecyclerView5 = this.d;
        if (pkItemExposeRecyclerView5 == null) {
            Intrinsics.throwUninitializedPropertyAccessException("mListView");
            pkItemExposeRecyclerView5 = null;
        }
        pkItemExposeRecyclerView5.setItemViewCacheSize(8);
        PkItemExposeRecyclerView pkItemExposeRecyclerView6 = this.d;
        if (pkItemExposeRecyclerView6 == null) {
            Intrinsics.throwUninitializedPropertyAccessException("mListView");
            pkItemExposeRecyclerView6 = null;
        }
        pkItemExposeRecyclerView6.setItemAnimator(null);
        PkItemExposeRecyclerView pkItemExposeRecyclerView7 = this.d;
        if (pkItemExposeRecyclerView7 == null) {
            Intrinsics.throwUninitializedPropertyAccessException("mListView");
        } else {
            pkItemExposeRecyclerView = pkItemExposeRecyclerView7;
        }
        pkItemExposeRecyclerView.addOnScrollListener(new ASListenerS31S0100000_43(this, 7));
    }

    @Override // X.AnonymousClass1782
    public final void Hf(int i, IRivalsSearchAnchorInfo searchAnchorInfo) {
        long jLIZJ;
        int iLIZJ;
        InterfaceC20907116ks interfaceC20907116ksLJIJI;
        InterfaceC20907116ks interfaceC20907116ksLJIJI2;
        InterfaceC20961816th interfaceC20961816thB9;
        int iLIZJ2;
        String str;
        String str2;
        InterfaceC20896516jA interfaceC20896516jALIZ;
        NextLiveData<Integer> nextLiveDataES;
        Intrinsics.checkNotNullParameter(searchAnchorInfo, "searchAnchorInfo");
        AnonymousClass1765 anonymousClass1765 = this.a;
        anonymousClass1765.getClass();
        C20903816kL c20903816kLLJIIIZ = C20901916k2.LJIIIZ();
        if (c20903816kLLJIIIZ != null) {
            jLIZJ = c20903816kLLJIIIZ.LIZJ();
        } else {
            jLIZJ = 0;
        }
        InterfaceC20887716hk interfaceC20887716hkLJIILIIL = C20901916k2.LJIILIIL();
        if (interfaceC20887716hkLJIILIIL != null) {
            iLIZJ = interfaceC20887716hkLJIILIIL.LIZJ();
        } else {
            iLIZJ = 0;
        }
        if (!C270180Abd.LIZ(iLIZJ, 64) && anonymousClass1765.LJIL != SearchSourceFlag.MAIN_LINK) {
            if (C20901916k2.LJJIZ() != null) {
                InterfaceC210069172i interfaceC210069172iLJJIZ = C20901916k2.LJJIZ();
                Intrinsics.checkNotNull(interfaceC210069172iLJJIZ);
                if (interfaceC210069172iLJJIZ.B9() != null) {
                    InterfaceC210069172i interfaceC210069172iLJJIZ2 = C20901916k2.LJJIZ();
                    Intrinsics.checkNotNull(interfaceC210069172iLJJIZ2);
                    InterfaceC20961816th interfaceC20961816thB92 = interfaceC210069172iLJJIZ2.B9();
                    if (interfaceC20961816thB92 != null) {
                        interfaceC20961816thB92.LJFF(new C20962016tj(jLIZJ, searchAnchorInfo.getRoomId(), 1, searchAnchorInfo.getUserId(), searchAnchorInfo.getSecUid(), "click_item_cancel", "", 0), null);
                    }
                }
            }
        } else if (C20901916k2.LJIJI() != null && (interfaceC20907116ksLJIJI = C20901916k2.LJIJI()) != null && interfaceC20907116ksLJIJI.B9() != null && (interfaceC20907116ksLJIJI2 = C20901916k2.LJIJI()) != null && (interfaceC20961816thB9 = interfaceC20907116ksLJIJI2.B9()) != null) {
            interfaceC20961816thB9.LJFF(new C20962016tj(jLIZJ, searchAnchorInfo.getRoomId(), 7, searchAnchorInfo.getUserId(), searchAnchorInfo.getSecUid(), "click_item_cancel", "", i), null);
        }
        InterfaceC20887716hk interfaceC20887716hkLJIILIIL2 = C20901916k2.LJIILIIL();
        if (interfaceC20887716hkLJIILIIL2 != null) {
            iLIZJ2 = interfaceC20887716hkLJIILIIL2.LIZJ();
        } else {
            iLIZJ2 = 0;
        }
        if (!C270180Abd.LIZ(iLIZJ2, 64) && (interfaceC20896516jALIZ = C20868716eg.LIZ()) != null && (nextLiveDataES = interfaceC20896516jALIZ.ES()) != null) {
            nextLiveDataES.setValue(0);
        }
        HashMap map = new HashMap();
        map.put("is_oncemore", "0");
        map.put("invitee_list", "search");
        map.put("is_recommend_list", "0");
        if (this.b.length() > 0) {
            str = "activity";
        } else {
            str = "routine";
        }
        map.put("pk_description", str);
        map.put("pk_activity_type", this.b);
        SearchSourceFlag searchSourceFlag = this.c;
        if (searchSourceFlag == SearchSourceFlag.INVITE_LINKING) {
            map.put("anchor_connection_type", "invite");
            map.put("connection_type", "manual_link");
            C20926216nx c20926216nxLJIIJJI = C20901916k2.LJIIJJI();
            if (c20926216nxLJIIJJI == null || (str2 = c20926216nxLJIIJJI.LIZIZ) == null) {
                str2 = "";
            }
            map.put("source", str2);
        } else if (searchSourceFlag == SearchSourceFlag.MAIN_LINK) {
            map.put("anchor_connection_type", "invite");
            map.put("connection_type", "manual_link");
            map.put("source", "link_banner");
        } else {
            map.put("source", "pk_banner");
        }
        map.put("invitee_id", String.valueOf(searchAnchorInfo.getUserId()));
        C1148580fsz c1148580fsz = new C1148580fsz();
        new C1148680ft9(c1148580fsz.LIZ).LIZIZ(map);
        C20936016pX c20936016pX = new C20936016pX();
        C210257179o c210257179oQR = ((InterfaceC1645700son) C658270Pl8.LIZ(InterfaceC1645700son.class)).QR();
        new C20935816pV(c210257179oQR).LIZIZ(300);
        ((ArrayList) c20936016pX.LIZ).add(c210257179oQR.LIZ);
        C20903916kM.LIZIZ(c20936016pX);
        c20936016pX.LIZIZ(LogCommon.ROOM);
        ((ArrayList) c1148580fsz.LIZIZ).addAll(c20936016pX.LIZ);
        RevenueGlobalScope.Companion companion = RevenueGlobalScope.Companion;
        ScopeManager.LIZ.getClass();
        Object objLJFF = ScopeManager.LJFF(companion, InterfaceC20867216eR.class);
        if (objLJFF != null) {
            ((InterfaceC20867216eR) objLJFF).LLIZLLLIL("livesdk_connection_invite_cancel", c1148580fsz.LIZIZ, c1148580fsz.LIZ);
            return;
        }
        throw new NullPointerException("null cannot be cast to non-null type com.bytedance.android.live.revenue.platform.log.api.ITeaLogServiceInternal");
    }

    @Override // X.AnonymousClass1782
    public final void N6(int i, IRivalsSearchAnchorInfo searchAnchorInfo) {
        IRoom iRoomK6;
        C173U c173uLJJJ;
        C173U c173uLJJJ2;
        ArrayList arrayList;
        int iLIZJ;
        InterfaceC20961816th interfaceC20961816thB9;
        int iLJ;
        String strLIZ;
        ILinkerInfo linkerInfo;
        List<ILinkedUserInfo> linkedUserInfos;
        Map<String, Long> linkMap;
        Intrinsics.checkNotNullParameter(searchAnchorInfo, "searchAnchorInfo");
        InterfaceC15980067j.LJJLIL.getClass();
        InterfaceC1642330sjM interfaceC1642330sjM = (InterfaceC1642330sjM) C1486800ogV.LJ(C15979067i.LIZ(), InterfaceC1642330sjM.class);
        if (interfaceC1642330sjM != null && (iRoomK6 = interfaceC1642330sjM.k6()) != null && (c173uLJJJ = C20901916k2.LJJJ()) != null && c173uLJJJ.LIZJ(i, 0, C1639270seQ.LIZ(iRoomK6.getOwner())) && (c173uLJJJ2 = C20901916k2.LJJJ()) != null && c173uLJJJ2.LIZ(i, C1639270seQ.LIZ(iRoomK6.getOwner()))) {
            AnonymousClass1765 anonymousClass1765 = this.a;
            long id = iRoomK6.getId();
            String activityName = this.b;
            anonymousClass1765.getClass();
            Intrinsics.checkNotNullParameter(activityName, "activityName");
            if (!anonymousClass1765.LJJIFFI) {
                anonymousClass1765.LJJIFFI = true;
                IClientAttachedInfo iClientAttachedInfoLIZIZ = null;
                if (searchAnchorInfo.getRivalExtraInfo() != null) {
                    anonymousClass1765.LJIIL = searchAnchorInfo.getRivalExtraInfo();
                }
                int iLJI = anonymousClass1765.LJI();
                IRoom room = searchAnchorInfo.getRoom();
                if (room != null && (linkMap = room.getLinkMap()) != null && linkMap.containsKey("7") && anonymousClass1765.LJIL == SearchSourceFlag.INVITE_LINKING) {
                    iLJI = 2;
                }
                IRivalExtraInfo rivalExtraInfo = searchAnchorInfo.getRivalExtraInfo();
                if (rivalExtraInfo != null && (linkerInfo = rivalExtraInfo.getLinkerInfo()) != null && (linkedUserInfos = linkerInfo.getLinkedUserInfos()) != null) {
                    arrayList = new ArrayList();
                    Iterator<T> it = linkedUserInfos.iterator();
                    while (it.hasNext()) {
                        String userId = ((ILinkedUserInfo) it.next()).getUserId();
                        if (userId != null) {
                            arrayList.add(userId);
                        }
                    }
                } else {
                    arrayList = null;
                }
                InterfaceC20887716hk interfaceC20887716hkLJIILIIL = C20901916k2.LJIILIIL();
                if (interfaceC20887716hkLJIILIIL != null) {
                    iLIZJ = interfaceC20887716hkLJIILIIL.LIZJ();
                } else {
                    iLIZJ = 0;
                }
                if (!C270180Abd.LIZ(iLIZJ, 64) && anonymousClass1765.LJIL != SearchSourceFlag.MAIN_LINK) {
                    if (C20901916k2.LJJJI() != null && searchAnchorInfo.getRoom() != null) {
                        AnonymousClass1743 anonymousClass1743 = C174Y.LIZJ;
                        if (anonymousClass1765.LJIL == SearchSourceFlag.INVITE_LINKING) {
                            anonymousClass1743 = C20922716nO.LIZJ;
                        }
                        IPKLinkBizDataService iPKLinkBizDataServiceLJJJI = C20901916k2.LJJJI();
                        Intrinsics.checkNotNull(iPKLinkBizDataServiceLJJJI);
                        IRoom room2 = searchAnchorInfo.getRoom();
                        long roomId = searchAnchorInfo.getRoomId();
                        String userId2 = searchAnchorInfo.getUserId();
                        String secUid = searchAnchorInfo.getSecUid();
                        String strLJIIJ = AnonymousClass1768.LJIIJ();
                        int iLJII = AnonymousClass1768.LJII();
                        int iLJI2 = anonymousClass1765.LJI();
                        String battleAttachedInfo = searchAnchorInfo.getBattleAttachedInfo();
                        C20939916qA c20939916qALJII = C20901916k2.LJII();
                        if (c20939916qALJII != null) {
                            iClientAttachedInfoLIZIZ = C20939916qA.LIZIZ(c20939916qALJII, anonymousClass1743, null, null, null, null, null, 120);
                        }
                        iPKLinkBizDataServiceLJJJI.mK(room2, roomId, userId2, secUid, 0, i, new C20940916qK(null, strLJIIJ, iLJII, activityName, iLJI2, null, battleAttachedInfo, 0, 0L, iClientAttachedInfoLIZIZ, null, null, IMPicInlineSdkPayload.DEFAULT));
                        return;
                    }
                    return;
                }
                if (C20901916k2.LJIJI() != null && searchAnchorInfo.getRoom() != null) {
                    AnonymousClass1743 anonymousClass17432 = C174X.LIZJ;
                    if (anonymousClass1765.LJIL == SearchSourceFlag.INVITE_LINKING) {
                        anonymousClass17432 = C20928716oM.LIZJ;
                    }
                    C20939916qA c20939916qALJII2 = C20901916k2.LJII();
                    if (c20939916qALJII2 != null) {
                        iClientAttachedInfoLIZIZ = C20939916qA.LIZIZ(c20939916qALJII2, anonymousClass17432, null, null, null, null, null, 124);
                    }
                    InterfaceC20907116ks interfaceC20907116ksLJIJI = C20901916k2.LJIJI();
                    if (interfaceC20907116ksLJIJI != null && (interfaceC20961816thB9 = interfaceC20907116ksLJIJI.B9()) != null) {
                        long roomId2 = searchAnchorInfo.getRoomId();
                        String userId3 = searchAnchorInfo.getUserId();
                        String secUid2 = searchAnchorInfo.getSecUid();
                        IRoom room3 = searchAnchorInfo.getRoom();
                        int iOrdinal = BizType.AnchorLink.ordinal();
                        C20903316kG c20903316kGLJJJJIZL = C20901916k2.LJJJJIZL();
                        if (c20903316kGLJJJJIZL != null) {
                            iLJ = c20903316kGLJJJJIZL.LJ();
                        } else {
                            iLJ = 0;
                        }
                        if (iClientAttachedInfoLIZIZ != null) {
                            strLIZ = C20877616g7.LIZ(iClientAttachedInfoLIZIZ);
                        } else {
                            strLIZ = "";
                        }
                        interfaceC20961816thB9.LJIIIIZZ(new C20986916xk(7, id, roomId2, i, 0, userId3, secUid2, room3, iOrdinal, "", 0, activityName, 0L, iLJI, null, 0, arrayList, "", "", "", iLJ, 0, 0L, strLIZ, "", null, null, null, 503316480), null);
                    }
                }
            }
        }
    }

    public C210170176f(AnonymousClass1765 mPresenter, String mActivityName, SearchSourceFlag searchSourceFlag) {
        Intrinsics.checkNotNullParameter(mPresenter, "mPresenter");
        Intrinsics.checkNotNullParameter(mActivityName, "mActivityName");
        Intrinsics.checkNotNullParameter(searchSourceFlag, "searchSourceFlag");
        this.a = mPresenter;
        this.b = mActivityName;
        this.c = searchSourceFlag;
    }

    @Override // X.AnonymousClass1782
    public final void K7(int i, IRivalsSearchAnchorInfo iRivalsSearchAnchorInfo, int i2) {
        long jLongValue;
        IRoom iRoomK6;
        String strLIZ;
        Integer numValueOf;
        String strValueOf;
        Object objValueOf;
        String strLJIIZILJ;
        ILinkerInfo linkerInfo;
        List<ILinkedUserInfo> linkedUserInfos;
        ILinkerInfo linkerInfo2;
        List<ILinkedUserInfo> linkedUserInfos2;
        String string;
        String str;
        IClientAttachedInfo iClientAttachedInfoLIZIZ;
        InterfaceC20961816th interfaceC20961816thB9;
        String strLIZ2;
        if (iRivalsSearchAnchorInfo != null && iRivalsSearchAnchorInfo.getRoom() != null && iRivalsSearchAnchorInfo.getRoom().getLinkMap() != null) {
            Long l = iRivalsSearchAnchorInfo.getRoom().getLinkMap().get("7");
            if (l != null) {
                jLongValue = l.longValue();
            } else {
                jLongValue = 0;
            }
            AnonymousClass1765 anonymousClass1765 = this.a;
            anonymousClass1765.getClass();
            InterfaceC15980067j.LJJLIL.getClass();
            InterfaceC1642330sjM interfaceC1642330sjM = (InterfaceC1642330sjM) C1486800ogV.LJ(C15979067i.LIZ(), InterfaceC1642330sjM.class);
            Integer numValueOf2 = null;
            if (interfaceC1642330sjM != null) {
                iRoomK6 = interfaceC1642330sjM.k6();
            } else {
                iRoomK6 = null;
            }
            if (iRivalsSearchAnchorInfo.getRivalExtraInfo() != null) {
                anonymousClass1765.LJIIL = iRivalsSearchAnchorInfo.getRivalExtraInfo();
            }
            if (anonymousClass1765.LJIJJLI && C20901916k2.LJIJI() != null && iRoomK6 != null && iRivalsSearchAnchorInfo.getRoom() != null) {
                C20939916qA c20939916qALJII = C20901916k2.LJII();
                if (c20939916qALJII != null) {
                    iClientAttachedInfoLIZIZ = C20939916qA.LIZIZ(c20939916qALJII, C174Z.LIZJ, null, null, null, null, null, 124);
                } else {
                    iClientAttachedInfoLIZIZ = null;
                }
                InterfaceC20907116ks interfaceC20907116ksLJIJI = C20901916k2.LJIJI();
                if (interfaceC20907116ksLJIJI != null && (interfaceC20961816thB9 = interfaceC20907116ksLJIJI.B9()) != null) {
                    long id = iRoomK6.getId();
                    long roomId = iRivalsSearchAnchorInfo.getRoomId();
                    String secUid = iRivalsSearchAnchorInfo.getSecUid();
                    Intrinsics.checkNotNull(secUid);
                    String userId = iRivalsSearchAnchorInfo.getUserId();
                    IRoom room = iRivalsSearchAnchorInfo.getRoom();
                    if (iClientAttachedInfoLIZIZ == null) {
                        strLIZ2 = "";
                    } else {
                        strLIZ2 = C20877616g7.LIZ(iClientAttachedInfoLIZIZ);
                    }
                    numValueOf2 = null;
                    interfaceC20961816thB9.LIZIZ(new C20987616xr(7, id, roomId, i, secUid, userId, jLongValue, room, 0, strLIZ2), null);
                }
            }
            HashMap map = new HashMap();
            String str2 = "0";
            map.put("is_oncemore", "0");
            map.put("invitee_list", "search");
            map.put("is_recommend_list", "0");
            map.put("anchor_connection_type", "apply");
            map.put("connection_type", "manual_link");
            map.put("source", "link_banner");
            C20926216nx c20926216nxLJIIJJI = C20901916k2.LJIIJJI();
            if (c20926216nxLJIIJJI == null) {
                strLIZ = "";
            } else {
                strLIZ = c20926216nxLJIIJJI.LIZ();
            }
            map.put("from_room_status", strLIZ);
            SearchSourceFlag searchSourceFlag = this.c;
            if (searchSourceFlag == SearchSourceFlag.INVITE_LINKING) {
                C20926216nx c20926216nxLJIIJJI2 = C20901916k2.LJIIJJI();
                if (c20926216nxLJIIJJI2 == null || (str = c20926216nxLJIIJJI2.LIZIZ) == null) {
                    str = "";
                }
                map.put("source", str);
                map.put("invite_mode", "connection");
            } else if (searchSourceFlag == SearchSourceFlag.MAIN_LINK) {
                map.put("source", "link_banner");
                map.put("invite_mode", "connection");
            } else {
                map.put("source", "pk_banner");
                map.put("invite_mode", "routine_pk");
            }
            map.put("invite_type", "anchor");
            InterfaceC20941316qO interfaceC20941316qOLIZ = C20982016wx.LIZ();
            if (interfaceC20941316qOLIZ != null) {
                numValueOf = Integer.valueOf(interfaceC20941316qOLIZ.LLILZ());
            } else {
                numValueOf = numValueOf2;
            }
            if (numValueOf == null || numValueOf.intValue() <= 1) {
                strValueOf = "0";
            } else {
                strValueOf = String.valueOf(numValueOf);
            }
            map.put("anchor_connect_status", strValueOf);
            IRoom room2 = iRivalsSearchAnchorInfo.getRoom();
            if (room2 != null) {
                objValueOf = Long.valueOf(room2.getRoomId());
            } else {
                objValueOf = numValueOf2;
            }
            map.put("invitee_room_id", String.valueOf(objValueOf));
            C20900016jj c20900016jjLJJJJZI = C20901916k2.LJJJJZI();
            if (c20900016jjLJJJJZI == null) {
                strLJIIZILJ = "";
            } else {
                strLJIIZILJ = c20900016jjLJJJJZI.LJIIZILJ();
            }
            map.put("room_status", strLJIIZILJ);
            if (C20901916k2.LJJJJZI() != null) {
                numValueOf2 = Integer.valueOf(C20905316ka.LIZIZ());
            }
            map.put("audience_connect_cnt", String.valueOf(numValueOf2));
            String userId2 = iRivalsSearchAnchorInfo.getUserId();
            userId2.toString();
            map.put("invitee_id", userId2);
            map.put("invitee_room_status", "live");
            map.put("invitee_connect_cnt", "0");
            map.put("connection_sub_type", "");
            map.put("list_num", String.valueOf(i2 + 1));
            IRivalExtraInfo rivalExtraInfo = iRivalsSearchAnchorInfo.getRivalExtraInfo();
            if (rivalExtraInfo != null && (linkerInfo = rivalExtraInfo.getLinkerInfo()) != null && (linkedUserInfos = linkerInfo.getLinkedUserInfos()) != null && linkedUserInfos.size() > 0) {
                map.put("connection_sub_type", "manual_nlink");
                map.put("invitee_room_status", "connection");
                IRivalExtraInfo rivalExtraInfo2 = iRivalsSearchAnchorInfo.getRivalExtraInfo();
                if (rivalExtraInfo2 != null && (linkerInfo2 = rivalExtraInfo2.getLinkerInfo()) != null && (linkedUserInfos2 = linkerInfo2.getLinkedUserInfos()) != null && (string = Integer.valueOf(linkedUserInfos2.size()).toString()) != null) {
                    str2 = string;
                }
                map.put("invitee_connect_cnt", str2);
            }
            C1148580fsz c1148580fsz = new C1148580fsz();
            new C1148680ft9(c1148580fsz.LIZ).LIZIZ(map);
            C20936016pX c20936016pX = new C20936016pX();
            C210257179o c210257179oQR = ((InterfaceC1645700son) C658270Pl8.LIZ(InterfaceC1645700son.class)).QR();
            new C20935816pV(c210257179oQR).LIZIZ(300);
            ((ArrayList) c20936016pX.LIZ).add(c210257179oQR.LIZ);
            C20903916kM.LIZIZ(c20936016pX);
            c20936016pX.LIZIZ(LogCommon.ROOM);
            ((ArrayList) c1148580fsz.LIZIZ).addAll(c20936016pX.LIZ);
            RevenueGlobalScope.Companion companion = RevenueGlobalScope.Companion;
            ScopeManager.LIZ.getClass();
            Object objLJFF = ScopeManager.LJFF(companion, InterfaceC20867216eR.class);
            if (objLJFF != null) {
                ((InterfaceC20867216eR) objLJFF).LLIZLLLIL("connection_invite", c1148580fsz.LIZIZ, c1148580fsz.LIZ);
                return;
            }
            throw new NullPointerException("null cannot be cast to non-null type com.bytedance.android.live.revenue.platform.log.api.ITeaLogServiceInternal");
        }
    }
}

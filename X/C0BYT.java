package X;

import Y.ACListenerS40S0100000_2;
import Y.ASListenerS0S0100000_2;
import android.content.Context;
import android.os.Bundle;
import android.text.Spannable;
import android.text.SpannableString;
import android.view.LayoutInflater;
import android.view.View;
import android.view.ViewGroup;
import android.widget.LinearLayout;
import android.widget.TextView;
import androidx.recyclerview.widget.LinearLayoutManager;
import androidx.recyclerview.widget.RecyclerView;
import com.GlobalProxyLancet;
import com.bytedance.android.live.api.IImageModel;
import com.bytedance.android.live.base.model.message.IText;
import com.bytedance.android.live.base.model.user.IBaseUser;
import com.bytedance.android.live.core.utils.ImageUtil;
import com.bytedance.android.live.core.utils.TimeUtils;
import com.bytedance.android.live.liveinteract.common.ui.OnlineFriendsCircleContainer;
import com.bytedance.android.live.liveinteract.linkpanel.list.BaseRefreshLayout;
import com.bytedance.android.live.liveinteract.plantform.model.IListUserEventInfo;
import com.bytedance.android.live.liveinteract.plantform.model.IListUserEventInfoKt;
import com.bytedance.android.live.liveinteract.plantform.model.PrepareApplyListData;
import com.bytedance.android.live.liveinteract.plantform.model.PrepareApplyUser;
import com.bytedance.android.live.liveinteract.videotalk.presenter.VideoRoomPreApplyPresenter;
import com.bytedance.android.live.user.IMiddlewareUserService;
import com.bytedance.android.live.utility.ServiceManager;
import com.bytedance.android.livesdk.config.link.VideoRoomPreApplyLinkUtils;
import com.bytedance.android.livesdk.ktvapi.IKtvService;
import com.bytedance.android.livesdk.log.MiddlewareLiveLogger;
import com.bytedance.android.livesdk.rxbus.RxBus;
import com.bytedance.android.livesdkapi.depend.model.live.IRoom;
import com.bytedance.android.livesdkapi.depend.model.live.Room;
import com.bytedance.common.utility.Lists;
import com.bytedance.memoryx.StringBuilderCache;
import com.bytedance.qmi.handler.base.QmiHandler;
import com.ss.android.ugc.aweme.R;
import com.ss.android.ugc.bytex.async.stack.TransmitHandler;
import com.ss.android.ugc.bytex.async.stack.broken_chain.CallbackRunnable;
import java.lang.ref.WeakReference;
import java.util.HashMap;
import java.util.Iterator;
import java.util.LinkedHashMap;
import java.util.LinkedList;
import java.util.List;
import kotlin.Pair;
import kotlin.collections.CollectionsKt__CollectionsKt;
import kotlin.collections.CollectionsKt__IterablesKt;
import kotlin.collections.CollectionsKt___CollectionsKt;
import kotlin.collections.MapsKt__MapsJVMKt;
import kotlin.jvm.internal.ALambdaS479S0200000_6;
import kotlin.jvm.internal.ALambdaS887S0100000_3;
import kotlin.jvm.internal.Intrinsics;
import kotlin.ranges.RangesKt___RangesKt;

/* renamed from: X.0BYT, reason: invalid class name */
/* loaded from: classes52.dex */
public final class C0BYT extends C0BYX {
    public BaseRefreshLayout f;
    public View h;
    public RecyclerView j;
    public LinearLayout k;
    public LinearLayout l;

    /* renamed from: m, reason: collision with root package name */
    public TextView f1407m;
    public TextView n;
    public TextView o;
    public OnlineFriendsCircleContainer p;
    public C849740XEz q;
    public IRoom s;

    /* renamed from: t, reason: collision with root package name */
    public final TransmitHandler f1408t;
    public PrepareApplyUser u;
    public final C0BYV v;
    public final LinkedList<Object> g = new LinkedList<>();
    public String r = "";

    @Override // X.C0BW2, X.C04YA, com.bytedance.scalpel.scenemanager.core.SceneInterface
    public final String getSceneFullName() {
        return "com/bytedance/android/live/liveinteract/videotalk/fragment/VideoRoomPreApplyFragment";
    }

    @Override // X.C0BW2, X.C04YA, com.bytedance.scalpel.scenemanager.core.SceneInterface
    public final String getSceneSimpleName() {
        return "VideoRoomPreApplyFragment";
    }

    @Override // X.C0BW2
    public final String getTitle() {
        return "";
    }

    @Override // X.C0BW2
    public final float vV() {
        return 240.0f;
    }

    @Override // X.C0BYX
    public final void EV() {
        PrepareApplyUser prepareApplyUser = this.u;
        if (prepareApplyUser != null) {
            prepareApplyUser.LJFF = false;
        }
        C849740XEz c849740XEz = this.q;
        if (c849740XEz != null) {
            c849740XEz.notifyDataSetChanged();
        }
    }

    @Override // X.C04YA, androidx.fragment.app.Fragment
    public final void onDestroy() {
        super.onDestroy();
        QmiHandler.removeCallbacksAndMessages2(this.f1408t, null);
    }

    /* JADX WARN: Type inference failed for: r0v7, types: [X.0BYV] */
    public C0BYT() {
        TransmitHandler transmitHandler = new TransmitHandler();
        QmiHandler.setName2(transmitHandler, "VideoRoomPreApplyFragment_<init>_handler");
        this.f1408t = transmitHandler;
        ((IMiddlewareUserService) ServiceManager.LJIIJ(IMiddlewareUserService.class)).user().isTalkRoomAdmin();
        this.v = new InterfaceC296020BcD() { // from class: X.0BYV
            @Override // X.InterfaceC296020BcD
            public final void LIZ(PrepareApplyUser prepareApplyUser) {
                String idString;
                Intrinsics.checkNotNullParameter(prepareApplyUser, "prepareApplyUser");
                C0BYT c0byt = this.LIZ;
                c0byt.u = prepareApplyUser;
                C0BYW c0byw = (C0BYW) c0byt.e;
                if (c0byw != null) {
                    IBaseUser user = prepareApplyUser.getUser();
                    if (user == null || (idString = user.getIdString()) == null) {
                        idString = "";
                    }
                    c0byw.LIZLLL(idString);
                }
            }
        };
    }

    @Override // androidx.fragment.app.Fragment, X.InterfaceC275220Ajl
    public final void setUserVisibleHint(boolean z) {
        super.setUserVisibleHint(z);
        RecyclerView recyclerView = this.j;
        if (recyclerView != null) {
            recyclerView.setNestedScrollingEnabled(z);
        }
        RecyclerView recyclerView2 = this.j;
        if (recyclerView2 != null) {
            recyclerView2.requestLayout();
        }
    }

    @Override // X.C04YA, androidx.fragment.app.Fragment
    public final void onCreate(Bundle bundle) {
        String ownerUserIdString;
        super.onCreate(bundle);
        Room currentRoom = C309360Bxj.LJIIJ().getCurrentRoom();
        this.s = currentRoom;
        if (currentRoom != null) {
            ownerUserIdString = currentRoom.getOwnerUserIdString();
        } else {
            ownerUserIdString = null;
        }
        Intrinsics.areEqual(ownerUserIdString, ((IMiddlewareUserService) ServiceManager.LJIIJ(IMiddlewareUserService.class)).user().getCurrentUserIdStr());
        VideoRoomPreApplyPresenter videoRoomPreApplyPresenter = new VideoRoomPreApplyPresenter(this.s, this);
        this.e = videoRoomPreApplyPresenter;
        videoRoomPreApplyPresenter.LIZ = this;
    }

    @Override // X.C0BYX
    public final void onFailed(Throwable throwable) {
        Intrinsics.checkNotNullParameter(throwable, "throwable");
        if (getView() == null) {
            return;
        }
        GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ThrowableLancet_thrPrintStackTrace(throwable);
        RecyclerView recyclerView = this.j;
        if (recyclerView != null) {
            recyclerView.setVisibility(8);
        }
        LinearLayout linearLayout = this.k;
        if (linearLayout != null) {
            linearLayout.setVisibility(8);
        }
        LinearLayout linearLayout2 = this.l;
        if (linearLayout2 != null) {
            linearLayout2.setVisibility(0);
        }
    }

    @Override // X.C0BYX
    public final void FV(String uidString) {
        Intrinsics.checkNotNullParameter(uidString, "uidString");
        PrepareApplyUser prepareApplyUser = this.u;
        if (prepareApplyUser != null) {
            prepareApplyUser.LJFF = true;
        }
        C849740XEz c849740XEz = this.q;
        if (c849740XEz != null) {
            c849740XEz.notifyDataSetChanged();
        }
        HashMap map = new HashMap();
        map.put("live_type", "video_live");
        map.put("applicant_id", uidString);
        map.put("source", "pre_apply");
        map.put("function_type", "new_audience");
        map.put("function_type2", "new_audience");
        MiddlewareLiveLogger.inst().sendLog("livesdk_anchor_audience_connection_pass", map, IRoom.class);
        RxBus.LIZJ().LIZ(new C0BYY(4));
        this.c.dismiss();
    }

    @Override // X.C04YA, androidx.fragment.app.Fragment
    public final void onViewCreated(View view, Bundle bundle) {
        Intrinsics.checkNotNullParameter(view, "view");
        super.onViewCreated(view, bundle);
        this.f = (BaseRefreshLayout) GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById(view, R.id._33k_res_0x7f0ac305);
        this.j = (RecyclerView) GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById(view, R.id.weg);
        this.h = GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById(view, R.id._33h_res_0x7f0ac302);
        this.k = (LinearLayout) GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById(view, R.id.hsp);
        this.l = (LinearLayout) GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById(view, R.id.error);
        this.f1407m = (TextView) GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById(view, R.id.vt6);
        this.n = (TextView) GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById(view, R.id.l7__res_0x7f0a5234);
        this.o = (TextView) GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById(view, R.id.l7j);
        GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById(view, R.id.hoe);
        this.p = (OnlineFriendsCircleContainer) GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById(view, R.id.jlh);
        C849740XEz c849740XEz = new C849740XEz();
        this.q = c849740XEz;
        RecyclerView recyclerView = this.j;
        if (recyclerView != null) {
            recyclerView.setAdapter(c849740XEz);
        }
        RecyclerView recyclerView2 = this.j;
        if (recyclerView2 != null) {
            recyclerView2.setLayoutManager(new LinearLayoutManager(getContext()));
        }
        C849740XEz c849740XEz2 = this.q;
        if (c849740XEz2 != null) {
            c849740XEz2.LLLLJI(C0BYA.class, new C0BYE());
        }
        C849740XEz c849740XEz3 = this.q;
        if (c849740XEz3 != null) {
            final C0BYV c0byv = this.v;
            c849740XEz3.LLLLJI(PrepareApplyUser.class, new C0XF0<PrepareApplyUser, C295940Bc5>(c0byv) { // from class: X.0Bbw
                public final InterfaceC296020BcD b;

                {
                    Intrinsics.checkNotNullParameter(c0byv, "callback");
                    this.b = c0byv;
                }

                @Override // X.C0XF0
                public final RecyclerView.ViewHolder LIZLLL(LayoutInflater inflater, ViewGroup parent) throws Throwable {
                    Intrinsics.checkNotNullParameter(inflater, "inflater");
                    Intrinsics.checkNotNullParameter(parent, "parent");
                    View viewCom_ss_android_ugc_aweme_lancet_ViewInflateLancet_inflate = GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ViewInflateLancet_inflate(inflater, R.layout.__res_0x7f0d3d58, parent, false);
                    List<InterfaceC295990BcA> listListOf = CollectionsKt__CollectionsKt.listOf((Object[]) new InterfaceC295990BcA[]{C295910Bc2.LIZ, C295900Bc1.LIZ, C295930Bc4.LIZ, C296120BcN.LIZ});
                    LinkedHashMap linkedHashMap = new LinkedHashMap(RangesKt___RangesKt.coerceAtLeast(MapsKt__MapsJVMKt.mapCapacity(CollectionsKt__IterablesKt.collectionSizeOrDefault(listListOf, 10)), 16));
                    for (InterfaceC295990BcA interfaceC295990BcA : listListOf) {
                        AbstractC296050BcG abstractC296050BcGLIZIZ = interfaceC295990BcA.LIZIZ();
                        Context context = inflater.getContext();
                        Intrinsics.checkNotNullExpressionValue(context, "getContext(...)");
                        Pair pair = new Pair(abstractC296050BcGLIZIZ, interfaceC295990BcA.LIZ(context, (ViewGroup) GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById(viewCom_ss_android_ugc_aweme_lancet_ViewInflateLancet_inflate, R.id.rx5)));
                        linkedHashMap.put(pair.getFirst(), pair.getSecond());
                    }
                    Intrinsics.checkNotNull(viewCom_ss_android_ugc_aweme_lancet_ViewInflateLancet_inflate);
                    return new C295940Bc5(viewCom_ss_android_ugc_aweme_lancet_ViewInflateLancet_inflate, this.b, linkedHashMap);
                }

                @Override // X.C0XF0
                public final void LIZIZ(RecyclerView.ViewHolder viewHolder, PrepareApplyUser prepareApplyUser) {
                    IListUserEventInfo eventInfo;
                    IText content;
                    boolean z;
                    String strExposeName;
                    final C295940Bc5 holder = (C295940Bc5) viewHolder;
                    final PrepareApplyUser item = prepareApplyUser;
                    Intrinsics.checkNotNullParameter(holder, "holder");
                    Intrinsics.checkNotNullParameter(item, "item");
                    holder.getClass();
                    IBaseUser baseUser = item.getBaseUser();
                    if (baseUser != null) {
                        holder.d.setText(baseUser.getNickName());
                        ImageUtil.LJIIL(holder.c, baseUser.getAvatarThumb());
                        GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_jarvis_UserActionLancet_setOnClickListener_com_ss_android_ugc_aweme_lancet_ViewClickLancet_setOnClickListener_com_ss_android_ugc_aweme_lancet_AdViewClickLancet_setOnClickListener_com_bytedance_timon_scenecontext_lancet_SceneContextLancet$ViewLancet_setOnClickListener(holder.c, C05F3.LIZ(500L, new ALambdaS887S0100000_3(baseUser, 90)));
                        int gender = baseUser.getGender();
                        if (gender != 1) {
                            if (gender != 2) {
                                holder.h.setVisibility(8);
                            } else {
                                holder.h.setVisibility(0);
                                holder.h.setImageResource(R.drawable.__res_0x7f086827);
                            }
                        } else {
                            holder.h.setVisibility(0);
                            holder.h.setImageResource(R.drawable.__res_0x7f086828);
                        }
                        LinearLayout linearLayout = holder.f;
                        GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_RemoveViewLancet_removeViews(linearLayout, 1, linearLayout.getChildCount() - 1);
                        InterfaceC295990BcA[] interfaceC295990BcAArr = new InterfaceC295990BcA[4];
                        C295910Bc2 c295910Bc2 = C295910Bc2.LIZ;
                        c295910Bc2.LJFF(baseUser);
                        if (!c295910Bc2.LJ()) {
                            c295910Bc2 = null;
                        }
                        interfaceC295990BcAArr[0] = c295910Bc2;
                        C295930Bc4 c295930Bc4 = C295930Bc4.LIZ;
                        c295930Bc4.LJFF(baseUser);
                        if (!c295930Bc4.LJ()) {
                            c295930Bc4 = null;
                        }
                        interfaceC295990BcAArr[1] = c295930Bc4;
                        C295900Bc1 c295900Bc1 = C295900Bc1.LIZ;
                        C295900Bc1.LIZIZ = new WeakReference<>(baseUser);
                        C295900Bc1.LIZJ = new WeakReference<>(item.getTags());
                        if (!c295900Bc1.LJ()) {
                            c295900Bc1 = null;
                        }
                        interfaceC295990BcAArr[2] = c295900Bc1;
                        C296120BcN c296120BcN = C296120BcN.LIZ;
                        c296120BcN.LJI(C296120BcN.LJ(baseUser, item.getTags()));
                        if (!c296120BcN.LJFF()) {
                            c296120BcN = null;
                        }
                        interfaceC295990BcAArr[3] = c296120BcN;
                        List listFilterNotNull = CollectionsKt___CollectionsKt.filterNotNull(CollectionsKt__CollectionsKt.mutableListOf(interfaceC295990BcAArr));
                        holder.k = "";
                        if (!((IKtvService) ServiceManager.LJIIJ(IKtvService.class)).isKtvComponentOpen() && !C309430Bxq.LJIJI()) {
                            z = false;
                        } else {
                            z = true;
                        }
                        for (InterfaceC295990BcA interfaceC295990BcA : C296060BcH.LIZLLL(listFilterNotNull, z)) {
                            View view2 = holder.b.get(interfaceC295990BcA.LIZIZ());
                            if (view2 != null) {
                                interfaceC295990BcA.LIZJ(view2, null);
                                holder.f.addView(view2);
                                if (interfaceC295990BcA.LIZLLL().length() > 0) {
                                    StringBuilder sb = StringBuilderCache.get();
                                    sb.append(holder.k);
                                    sb.append(interfaceC295990BcA.LIZLLL());
                                    sb.append(',');
                                    holder.k = StringBuilderCache.release(sb);
                                }
                            }
                        }
                        if (holder.k.length() > 0) {
                            String str = holder.k;
                            String strSubstring = str.substring(0, str.length() - 1);
                            Intrinsics.checkNotNullExpressionValue(strSubstring, "substring(...)");
                            holder.k = strSubstring;
                        }
                        if (item.LJFF) {
                            holder.g.setText(C1621630sBy.LJJIII(R.string.__res_0x7f11a1b7));
                            holder.g.setBackgroundResource(R.drawable.__res_0x7f086312);
                        } else {
                            holder.g.setText(C1621630sBy.LJJIII(R.string.__res_0x7f11a1b2));
                            holder.g.setBackgroundResource(R.drawable.__res_0x7f08633b);
                        }
                        if (!item.getMHasExposed()) {
                            String idString = baseUser.getIdString();
                            boolean z2 = holder.i;
                            String str2 = holder.k;
                            IListUserEventInfo eventInfo2 = item.getEventInfo();
                            if (eventInfo2 != null) {
                                strExposeName = IListUserEventInfoKt.exposeName(eventInfo2);
                            } else {
                                strExposeName = null;
                            }
                            C295190Bas.LJIIJJI(idString, true, "", "list", z2, str2, strExposeName, "pre_request", 992);
                        }
                        GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_jarvis_UserActionLancet_setOnClickListener_com_ss_android_ugc_aweme_lancet_ViewClickLancet_setOnClickListener_com_ss_android_ugc_aweme_lancet_AdViewClickLancet_setOnClickListener_com_bytedance_timon_scenecontext_lancet_SceneContextLancet$ViewLancet_setOnClickListener(holder.g, C05F3.LIZ(500L, new ALambdaS479S0200000_6(item, holder, 40)));
                    }
                    final String timeDescription = TimeUtils.getTimeDescription(C1621630sBy.LJI(), item.LIZ() * 1000);
                    if (C0Q6W.LLF() && (eventInfo = item.getEventInfo()) != null && eventInfo.getContent() != null) {
                        AnonymousClass0671.LIZ.getClass();
                        C1596210rWy c1596210rWy = C1596210rWy.LIZIZ;
                        IListUserEventInfo eventInfo3 = item.getEventInfo();
                        if (eventInfo3 != null) {
                            content = eventInfo3.getContent();
                        } else {
                            content = null;
                        }
                        Intrinsics.checkNotNull(content);
                        c1596210rWy.LJ(content, null, new C15812060x(0.0f), new InterfaceC1596470rXO() { // from class: X.0Bc9
                            @Override // X.InterfaceC1596470rXO
                            public final void LIZ(IImageModel model) {
                                Intrinsics.checkNotNullParameter(model, "model");
                            }

                            @Override // X.InterfaceC1596470rXO
                            public final void LIZJ(SpannableString spannable, C1596560rXX info) {
                                Spannable spannableWrapperText;
                                Intrinsics.checkNotNullParameter(spannable, "spannable");
                                Intrinsics.checkNotNullParameter(info, "info");
                                TextView textView = holder.e;
                                IListUserEventInfo eventInfo4 = item.getEventInfo();
                                if (eventInfo4 != null) {
                                    String str3 = timeDescription;
                                    Intrinsics.checkNotNull(str3);
                                    spannableWrapperText = IListUserEventInfoKt.wrapperText(eventInfo4, spannable, str3);
                                } else {
                                    spannableWrapperText = null;
                                }
                                textView.setText(spannableWrapperText);
                            }
                        });
                    } else {
                        holder.e.setText(timeDescription);
                    }
                    item.setMHasExposed(true);
                }
            });
        }
        C849740XEz c849740XEz4 = this.q;
        if (c849740XEz4 != null) {
            c849740XEz4.a = this.g;
        }
        TextView textView = this.n;
        if (textView != null) {
            textView.setVisibility(8);
        }
        OnlineFriendsCircleContainer onlineFriendsCircleContainer = this.p;
        if (onlineFriendsCircleContainer != null) {
            onlineFriendsCircleContainer.setVisibility(8);
        }
        BaseRefreshLayout baseRefreshLayout = this.f;
        if (baseRefreshLayout != null) {
            baseRefreshLayout.setmIsDisable(false);
        }
        BaseRefreshLayout baseRefreshLayout2 = this.f;
        if (baseRefreshLayout2 != null) {
            baseRefreshLayout2.setOnRefreshListener(new InterfaceC2276651Dx6() { // from class: X.0BYU
                @Override // X.InterfaceC2276651Dx6
                public final void onFinish() {
                }

                @Override // X.InterfaceC2276651Dx6
                public final void onLoose() {
                }

                @Override // X.InterfaceC2276651Dx6
                public final void onNormal() {
                    View view2 = this.LIZ.h;
                    if (view2 != null) {
                        view2.setVisibility(0);
                    }
                }

                @Override // X.InterfaceC2276651Dx6
                public final void onRefresh() {
                    this.LIZ.g.clear();
                    C0BYW c0byw = (C0BYW) this.LIZ.e;
                    if (c0byw != null) {
                        c0byw.LJ(20, "", true);
                    }
                }
            });
        }
        RecyclerView recyclerView3 = this.j;
        if (recyclerView3 != null) {
            recyclerView3.addOnScrollListener(new ASListenerS0S0100000_2(this, 12));
        }
        TextView textView2 = this.f1407m;
        if (textView2 != null) {
            GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_jarvis_UserActionLancet_setOnClickListener_com_ss_android_ugc_aweme_lancet_ViewClickLancet_setOnClickListener_com_ss_android_ugc_aweme_lancet_AdViewClickLancet_setOnClickListener_com_bytedance_timon_scenecontext_lancet_SceneContextLancet$ViewLancet_setOnClickListener(textView2, new ACListenerS40S0100000_2(this, 4594));
        }
        PrepareApplyListData prepareApplyListDataLoadPrepareApplyListData = VideoRoomPreApplyLinkUtils.INSTANCE.loadPrepareApplyListData();
        if (prepareApplyListDataLoadPrepareApplyListData != null) {
            List<PrepareApplyUser> listLIZ = prepareApplyListDataLoadPrepareApplyListData.LIZ();
            boolean zLIZJ = prepareApplyListDataLoadPrepareApplyListData.LIZJ();
            String strLIZLLL = prepareApplyListDataLoadPrepareApplyListData.LIZLLL();
            if (strLIZLLL == null) {
                strLIZLLL = "";
            }
            CV(strLIZLLL, listLIZ, zLIZJ);
            return;
        }
        C0BYW c0byw = (C0BYW) this.e;
        if (c0byw == null) {
            return;
        }
        c0byw.LJ(20, "", true);
    }

    @Override // androidx.fragment.app.Fragment
    public final View onCreateView(LayoutInflater inflater, ViewGroup viewGroup, Bundle bundle) {
        Intrinsics.checkNotNullParameter(inflater, "inflater");
        return GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ViewInflateLancet_inflate(inflater, R.layout.__res_0x7f0d39aa, viewGroup, false);
    }

    @Override // X.C0BYX
    public final void CV(String cursor, List list, boolean z) {
        int size;
        LinkedList<Object> linkedList;
        String idString;
        IBaseUser baseUser;
        Intrinsics.checkNotNullParameter(cursor, "cursor");
        VideoRoomPreApplyLinkUtils videoRoomPreApplyLinkUtils = VideoRoomPreApplyLinkUtils.INSTANCE;
        if (list != null) {
            size = list.size();
        } else {
            size = 0;
        }
        videoRoomPreApplyLinkUtils.setPreApplyGuestCountFromApplyPanel(size);
        if (getView() == null) {
            return;
        }
        final BaseRefreshLayout baseRefreshLayout = this.f;
        if (baseRefreshLayout != null && baseRefreshLayout.e) {
            this.f1408t.postDelayed(new Runnable() { // from class: X.0BYD
                public CallbackRunnable _d_p;

                @Override // java.lang.Runnable
                public final void run() {
                    baseRefreshLayout.A.run();
                }
            }, 1000L);
        }
        C849740XEz c849740XEz = this.q;
        if (c849740XEz != null) {
            if (list != null && !list.isEmpty()) {
                C0BYA c0bya = new C0BYA();
                LinkedList linkedList2 = new LinkedList();
                Iterator it = list.iterator();
                while (it.hasNext()) {
                    PrepareApplyUser prepareApplyUser = (PrepareApplyUser) it.next();
                    Iterator<Object> it2 = this.g.iterator();
                    Intrinsics.checkNotNullExpressionValue(it2, "iterator(...)");
                    while (true) {
                        if (it2.hasNext()) {
                            Object next = it2.next();
                            if (next instanceof PrepareApplyUser) {
                                IBaseUser baseUser2 = ((PrepareApplyUser) next).getBaseUser();
                                String idString2 = null;
                                if (baseUser2 != null) {
                                    idString = baseUser2.getIdString();
                                } else {
                                    idString = null;
                                }
                                if (prepareApplyUser != null && (baseUser = prepareApplyUser.getBaseUser()) != null) {
                                    idString2 = baseUser.getIdString();
                                }
                                if (Intrinsics.areEqual(idString, idString2)) {
                                    break;
                                }
                            }
                        } else {
                            linkedList2.add(prepareApplyUser);
                            break;
                        }
                    }
                }
                if (this.g.size() > 0 && (this.g.getLast() instanceof C0BYA)) {
                    this.g.removeLast();
                }
                this.g.addAll(linkedList2);
                if (!z) {
                    c0bya.LIZ = 1;
                } else {
                    c0bya.LIZ = 0;
                }
                this.g.add(c0bya);
                linkedList = this.g;
            } else {
                linkedList = this.g;
            }
            c849740XEz.a = linkedList;
        }
        C849740XEz c849740XEz2 = this.q;
        if (c849740XEz2 != null) {
            c849740XEz2.notifyDataSetChanged();
        }
        if (Lists.isEmpty(this.g)) {
            RecyclerView recyclerView = this.j;
            if (recyclerView != null) {
                recyclerView.setVisibility(8);
            }
            LinearLayout linearLayout = this.k;
            if (linearLayout != null) {
                linearLayout.setVisibility(0);
            }
            TextView textView = this.n;
            if (textView != null) {
                textView.setVisibility(8);
            }
            OnlineFriendsCircleContainer onlineFriendsCircleContainer = this.p;
            if (onlineFriendsCircleContainer != null) {
                onlineFriendsCircleContainer.setVisibility(8);
            }
            TextView textView2 = this.o;
            if (textView2 != null) {
                textView2.setText(C1621630sBy.LJJIII(R.string.__res_0x7f119ca0));
            }
            LinearLayout linearLayout2 = this.l;
            if (linearLayout2 != null) {
                linearLayout2.setVisibility(8);
            }
        } else {
            RecyclerView recyclerView2 = this.j;
            if (recyclerView2 != null) {
                recyclerView2.setVisibility(0);
            }
            LinearLayout linearLayout3 = this.k;
            if (linearLayout3 != null) {
                linearLayout3.setVisibility(8);
            }
            LinearLayout linearLayout4 = this.l;
            if (linearLayout4 != null) {
                linearLayout4.setVisibility(8);
            }
        }
        this.r = cursor;
    }
}

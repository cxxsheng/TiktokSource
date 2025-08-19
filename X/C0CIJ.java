package X;

import Y.ACListenerS41S0100000_3;
import android.content.Context;
import android.content.res.Configuration;
import android.graphics.Rect;
import android.os.Bundle;
import android.view.LayoutInflater;
import android.view.MotionEvent;
import android.view.View;
import android.view.ViewGroup;
import android.widget.FrameLayout;
import android.widget.TextView;
import androidx.recyclerview.widget.DiffUtil;
import androidx.recyclerview.widget.LinearLayoutManager;
import androidx.recyclerview.widget.RecyclerView;
import com.GlobalProxyLancet;
import com.bytedance.android.live.api.IImageModel;
import com.bytedance.android.live.base.model.user.IBaseUser;
import com.bytedance.android.live.core.utils.ImageLoader;
import com.bytedance.android.live.core.widget.HSImageView;
import com.bytedance.android.live.liveinteract.floatwindow.onlinewindow.LinkmicOnlineFloatWindowManager;
import com.bytedance.android.live.liveinteract.plantform.model.ILinkPlayerInfoBridge;
import com.bytedance.android.livesdk.utils.LiveBlurProcessor;
import com.bytedance.android.livesdkapi.depend.model.live.IRoom;
import com.bytedance.android.replay.ReplayContext;
import com.bytedance.common.profilesdk.ProfileManager;
import com.bytedance.qss.common.catcher.CatcherTrace;
import com.ss.android.ugc.aweme.R;
import defpackage.v2;
import java.util.ArrayList;
import java.util.Collection;
import java.util.Iterator;
import java.util.List;
import kotlin.collections.CollectionsKt__CollectionsKt;
import kotlin.collections.CollectionsKt___CollectionsKt;
import kotlin.jvm.internal.Intrinsics;

/* renamed from: X.0CIJ, reason: invalid class name */
/* loaded from: classes52.dex */
public final class C0CIJ extends FrameLayout {
    public final InterfaceC1657506Ug a;
    public HSImageView b;
    public HSImageView c;
    public RecyclerView d;
    public ViewGroup e;
    public TextView f;
    public TextView g;
    public ViewGroup h;
    public ViewGroup i;
    public TextView j;
    public TextView k;
    public View l;

    /* renamed from: m, reason: collision with root package name */
    public TextView f1441m;
    public IRoom n;
    public List<ILinkPlayerInfoBridge> o;
    public C0CIK p;

    @Override // android.view.View
    public final void onConfigurationChanged(Configuration configuration) {
        super.onConfigurationChanged(configuration);
        String str = LinkmicOnlineFloatWindowManager.W;
        C04OI.LIZ().LIZJ();
    }

    @Override // android.view.View
    public final boolean onTouchEvent(MotionEvent motionEvent) {
        Boolean boolValueOf = Boolean.valueOf(super.onTouchEvent(motionEvent));
        if (boolValueOf != null) {
            boolean zBooleanValue = boolValueOf.booleanValue();
            try {
                if (ReplayContext.LJFF.LIZIZ && C0XNL.LIZLLL.LIZIZ()) {
                    v2.LIZJ(zBooleanValue, motionEvent, this);
                    return zBooleanValue;
                }
            } catch (Exception e) {
                CatcherTrace.reportThrowable(e, "c.b.a.l.liv1.fl.onlinewindow.LinkmicOnlineFloatView", "com_bytedance_android_live_liveinteract_floatwindow_onlinewindow_LinkmicOnlineFloatView_com_bytedance_android_replay_business_touch_TouchEventLancet_onTouchEvent", "java/lang/Exception", ProfileManager.VERSION);
            }
            return zBooleanValue;
        }
        throw new NullPointerException("null cannot be cast to non-null type kotlin.Boolean");
    }

    public final void LIZ(boolean z) {
        RecyclerView.ViewHolder viewHolderFindViewHolderForAdapterPosition;
        Object next;
        Iterator<T> it = this.o.iterator();
        do {
            viewHolderFindViewHolderForAdapterPosition = null;
            if (it.hasNext()) {
                next = it.next();
            } else {
                return;
            }
        } while (!C309430Bxq.LJJ((ILinkPlayerInfoBridge) next));
        if (next != null) {
            if (this.o.size() >= 4) {
                RecyclerView recyclerView = this.d;
                if (recyclerView != null) {
                    viewHolderFindViewHolderForAdapterPosition = recyclerView.findViewHolderForAdapterPosition(3);
                }
            } else {
                RecyclerView recyclerView2 = this.d;
                if (recyclerView2 != null) {
                    viewHolderFindViewHolderForAdapterPosition = recyclerView2.findViewHolderForAdapterPosition(this.o.size() - 1);
                }
            }
            if (viewHolderFindViewHolderForAdapterPosition instanceof C0CIN) {
                ((C0CIN) viewHolderFindViewHolderForAdapterPosition).h2(z);
            }
        }
    }

    public final void setInitState(IRoom iRoom) {
        HSImageView hSImageView;
        this.n = iRoom;
        RecyclerView recyclerView = this.d;
        if (recyclerView != null) {
            recyclerView.setVisibility(0);
        }
        TextView textView = this.f1441m;
        if (textView != null) {
            textView.setVisibility(0);
        }
        ViewGroup viewGroup = this.h;
        if (viewGroup != null) {
            viewGroup.setVisibility(8);
        }
        ViewGroup viewGroup2 = this.i;
        if (viewGroup2 != null) {
            viewGroup2.setVisibility(8);
        }
        ViewGroup viewGroup3 = this.e;
        if (viewGroup3 != null) {
            viewGroup3.setVisibility(8);
        }
        float fLJJI = C1621630sBy.LJJI() / C1621630sBy.LJIL();
        if (iRoom != null) {
            IImageModel cover = iRoom.getCover();
            if (cover != null) {
                ImageLoader.LJIIIZ(this.b, cover, new LiveBlurProcessor(5, fLJJI, null));
            }
            if (iRoom.getRoomVisibilityRange() == 15 && (hSImageView = this.c) != null) {
                hSImageView.setVisibility(0);
            }
        }
    }

    public final void setGuestListWithDiffUpdate(List<ILinkPlayerInfoBridge> newList) {
        boolean z;
        final List<? extends ILinkPlayerInfoBridge> mutableList;
        Intrinsics.checkNotNullParameter(newList, "newList");
        this.o = newList;
        C0CIK c0cik = this.p;
        if (c0cik != null) {
            Iterator<ILinkPlayerInfoBridge> it = newList.iterator();
            int i = 0;
            while (true) {
                if (it.hasNext()) {
                    if (C309430Bxq.LJJ(it.next())) {
                        break;
                    } else {
                        i++;
                    }
                } else {
                    i = -1;
                    break;
                }
            }
            if (newList.size() > 4) {
                z = true;
            } else {
                z = false;
            }
            if (z != c0cik.c) {
                c0cik.c = z;
                if (newList.size() > 2) {
                    c0cik.notifyItemChanged(2);
                }
            }
            if (i != -1) {
                List mutableList2 = CollectionsKt___CollectionsKt.toMutableList((Collection) newList);
                Object objRemove = mutableList2.remove(i);
                ArrayList arrayList = new ArrayList();
                int i2 = 0;
                for (Object obj : mutableList2) {
                    int i3 = i2 + 1;
                    if (i2 < 0) {
                        CollectionsKt__CollectionsKt.throwIndexOverflow();
                    } else {
                        if (i2 < 3) {
                        }
                        i2 = i3;
                    }
                    arrayList.add(obj);
                    i2 = i3;
                }
                mutableList = CollectionsKt___CollectionsKt.toMutableList((Collection) arrayList);
                mutableList.add(objRemove);
            } else {
                ArrayList arrayList2 = new ArrayList();
                int i4 = 0;
                for (Object obj2 : newList) {
                    int i5 = i4 + 1;
                    if (i4 < 0) {
                        CollectionsKt__CollectionsKt.throwIndexOverflow();
                    } else {
                        if (i4 < 4) {
                        }
                        i4 = i5;
                    }
                    arrayList2.add(obj2);
                    i4 = i5;
                }
                mutableList = CollectionsKt___CollectionsKt.toMutableList((Collection) arrayList2);
            }
            final List<? extends ILinkPlayerInfoBridge> list = c0cik.b;
            DiffUtil.DiffResult diffResultCalculateDiff = DiffUtil.calculateDiff(new DiffUtil.Callback(list, mutableList) { // from class: X.0BzC
                public final List<Object> a;
                public final List<Object> b;

                @Override // androidx.recyclerview.widget.DiffUtil.Callback
                public final int getNewListSize() {
                    return this.b.size();
                }

                @Override // androidx.recyclerview.widget.DiffUtil.Callback
                public final int getOldListSize() {
                    return this.a.size();
                }

                {
                    Intrinsics.checkNotNullParameter(list, "oldDatas");
                    Intrinsics.checkNotNullParameter(mutableList, "newDatas");
                    this.a = list;
                    this.b = mutableList;
                }

                @Override // androidx.recyclerview.widget.DiffUtil.Callback
                public final boolean areContentsTheSame(int i6, int i7) {
                    Object obj3 = this.a.get(i6);
                    Object obj4 = this.b.get(i7);
                    if (!Intrinsics.areEqual(obj3.getClass(), obj4.getClass()) || !(obj3 instanceof ILinkPlayerInfoBridge) || !(obj4 instanceof ILinkPlayerInfoBridge)) {
                        return false;
                    }
                    ILinkPlayerInfoBridge iLinkPlayerInfoBridge = (ILinkPlayerInfoBridge) obj3;
                    ILinkPlayerInfoBridge iLinkPlayerInfoBridge2 = (ILinkPlayerInfoBridge) obj4;
                    if (iLinkPlayerInfoBridge.getTalkState() != iLinkPlayerInfoBridge2.getTalkState() || iLinkPlayerInfoBridge.getSilenceStatus() != iLinkPlayerInfoBridge2.getSilenceStatus()) {
                        return false;
                    }
                    return true;
                }

                @Override // androidx.recyclerview.widget.DiffUtil.Callback
                public final boolean areItemsTheSame(int i6, int i7) {
                    String idString;
                    Object obj3 = this.a.get(i6);
                    Object obj4 = this.b.get(i7);
                    if (!Intrinsics.areEqual(obj3.getClass(), obj4.getClass())) {
                        return false;
                    }
                    if ((obj3 instanceof ILinkPlayerInfoBridge) && (obj4 instanceof ILinkPlayerInfoBridge)) {
                        IBaseUser user = ((ILinkPlayerInfoBridge) obj3).getUser();
                        String idString2 = null;
                        if (user != null) {
                            idString = user.getIdString();
                        } else {
                            idString = null;
                        }
                        IBaseUser user2 = ((ILinkPlayerInfoBridge) obj4).getUser();
                        if (user2 != null) {
                            idString2 = user2.getIdString();
                        }
                        if (!Intrinsics.areEqual(idString, idString2)) {
                            return false;
                        }
                        return true;
                    }
                    return true;
                }

                @Override // androidx.recyclerview.widget.DiffUtil.Callback
                public final Object getChangePayload(int i6, int i7) {
                    Bundle bundle = new Bundle();
                    Object obj3 = this.a.get(i6);
                    Object obj4 = this.b.get(i7);
                    if ((obj3 instanceof ILinkPlayerInfoBridge) && (obj4 instanceof ILinkPlayerInfoBridge)) {
                        ILinkPlayerInfoBridge iLinkPlayerInfoBridge = (ILinkPlayerInfoBridge) obj3;
                        ILinkPlayerInfoBridge iLinkPlayerInfoBridge2 = (ILinkPlayerInfoBridge) obj4;
                        if (iLinkPlayerInfoBridge.getTalkState() != iLinkPlayerInfoBridge2.getTalkState()) {
                            bundle.putInt("payload_key_talk_state_change", iLinkPlayerInfoBridge2.getTalkState());
                        }
                        if (iLinkPlayerInfoBridge.getSilenceStatus() != iLinkPlayerInfoBridge2.getSilenceStatus()) {
                            bundle.putInt("payload_key_mute_state_change", iLinkPlayerInfoBridge2.getSilenceStatus());
                        }
                    }
                    return bundle;
                }
            }, true);
            Intrinsics.checkNotNullExpressionValue(diffResultCalculateDiff, "calculateDiff(...)");
            diffResultCalculateDiff.dispatchUpdatesTo(c0cik);
            c0cik.b = mutableList;
        }
    }

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public C0CIJ(Context context, InterfaceC1657506Ug listener) {
        super(context);
        Intrinsics.checkNotNullParameter(context, "context");
        Intrinsics.checkNotNullParameter(listener, "listener");
        this.a = listener;
        this.o = new ArrayList();
        View viewInflate = LayoutInflater.from(getContext()).inflate(R.layout.__res_0x7f0d3f02, this);
        this.b = (HSImageView) GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById(viewInflate, R.id.i_a_res_0x7f0a3fb2);
        this.c = (HSImageView) GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById(viewInflate, R.id.i_b_res_0x7f0a3fb3);
        this.d = (RecyclerView) GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById(viewInflate, R.id.i_j_res_0x7f0a3fbb);
        this.e = (ViewGroup) GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById(viewInflate, R.id.i_h_res_0x7f0a3fb9);
        this.f = (TextView) GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById(viewInflate, R.id.i_i_res_0x7f0a3fba);
        this.g = (TextView) GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById(viewInflate, R.id.i_9_res_0x7f0a3fad);
        this.h = (ViewGroup) GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById(viewInflate, R.id.i_c_res_0x7f0a3fb4);
        this.i = (ViewGroup) GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById(viewInflate, R.id.i___res_0x7f0a3fae);
        this.j = (TextView) GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById(viewInflate, R.id.i_e_res_0x7f0a3fb6);
        this.k = (TextView) GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById(viewInflate, R.id.i_f_res_0x7f0a3fb7);
        this.f1441m = (TextView) GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById(viewInflate, R.id.i_k_res_0x7f0a3fbc);
        this.l = GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById(viewInflate, R.id._1bc_res_0x7f0ab1f8);
        Context context2 = getContext();
        Intrinsics.checkNotNullExpressionValue(context2, "getContext(...)");
        this.p = new C0CIK(context2, this.o);
        RecyclerView recyclerView = this.d;
        if (recyclerView != null) {
            LinearLayoutManager linearLayoutManager = new LinearLayoutManager(getContext());
            linearLayoutManager.setOrientation(0);
            recyclerView.setLayoutManager(linearLayoutManager);
        }
        RecyclerView recyclerView2 = this.d;
        if (recyclerView2 != null) {
            recyclerView2.addItemDecoration(new RecyclerView.ItemDecoration() { // from class: X.05Ts
                @Override // androidx.recyclerview.widget.RecyclerView.ItemDecoration
                public final void getItemOffsets(Rect outRect, View view, RecyclerView parent, RecyclerView.State state) {
                    Intrinsics.checkNotNullParameter(outRect, "outRect");
                    Intrinsics.checkNotNullParameter(view, "view");
                    Intrinsics.checkNotNullParameter(parent, "parent");
                    Intrinsics.checkNotNullParameter(state, "state");
                    if (parent.getChildAdapterPosition(view) != 0) {
                        outRect.left = -C1621630sBy.LIZJ(30.0f);
                    }
                }
            });
        }
        RecyclerView recyclerView3 = this.d;
        if (recyclerView3 != null) {
            recyclerView3.setAdapter(this.p);
        }
        GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_jarvis_UserActionLancet_setOnClickListener_com_ss_android_ugc_aweme_lancet_ViewClickLancet_setOnClickListener_com_ss_android_ugc_aweme_lancet_AdViewClickLancet_setOnClickListener_com_bytedance_timon_scenecontext_lancet_SceneContextLancet$ViewLancet_setOnClickListener(viewInflate, new ACListenerS41S0100000_3(this, 58));
        HSImageView hSImageView = this.c;
        if (hSImageView != null) {
            GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_jarvis_UserActionLancet_setOnClickListener_com_ss_android_ugc_aweme_lancet_ViewClickLancet_setOnClickListener_com_ss_android_ugc_aweme_lancet_AdViewClickLancet_setOnClickListener_com_bytedance_timon_scenecontext_lancet_SceneContextLancet$ViewLancet_setOnClickListener(hSImageView, new ACListenerS41S0100000_3(this, 59));
        }
        if (((Boolean) C0Q6W.e3.getValue(null, C0Q6W.LIZ[443])).booleanValue()) {
            HSImageView hSImageView2 = this.c;
            if (hSImageView2 != null) {
                hSImageView2.setVisibility(8);
                return;
            }
            return;
        }
        HSImageView hSImageView3 = this.c;
        if (hSImageView3 == null) {
            return;
        }
        hSImageView3.setVisibility(0);
    }
}

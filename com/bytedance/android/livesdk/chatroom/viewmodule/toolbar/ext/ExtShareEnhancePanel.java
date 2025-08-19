package com.bytedance.android.livesdk.chatroom.viewmodule.toolbar.ext;

import X.C04YG;
import X.C0HJN;
import X.C1621630sBy;
import X.C1637570sbg;
import X.C1782906ro;
import X.C1787906sc;
import X.C1788006sd;
import X.C1788106se;
import X.C1796606u1;
import X.C849740XEz;
import X.C945080aal;
import X.InterfaceC1162204Zt;
import X.InterfaceC1788506si;
import X.InterfaceC1822606yD;
import X.InterfaceC1824506yW;
import Y.AFunctionS439S0100000_3;
import android.content.Context;
import android.view.LayoutInflater;
import android.view.View;
import android.view.ViewGroup;
import android.widget.TextView;
import androidx.fragment.app.Fragment;
import androidx.fragment.app.FragmentManager;
import androidx.recyclerview.widget.LinearLayoutManager;
import androidx.recyclerview.widget.RecyclerView;
import com.GlobalProxyLancet;
import com.bytedance.android.live.base.model.ImageModel;
import com.bytedance.android.live.base.model.ModelUtilsKt;
import com.bytedance.android.live.core.log.ALogger;
import com.bytedance.android.live.core.utils.rxutils.RxUtil;
import com.bytedance.android.live.utility.ServiceManager;
import com.bytedance.android.livehostapi.foundation.IMiddlewareHostApp;
import com.bytedance.android.livesdk.chatroom.RoomContext;
import com.bytedance.android.livesdk.chatroom.ui.DouyinLoadingLayout;
import com.bytedance.android.livesdk.chatroom.viewmodule.toolbar.ext.ExtShareEnhancePanel;
import com.bytedance.android.livesdkapi.depend.model.live.Room;
import com.bytedance.common.profilesdk.ProfileManager;
import com.ss.android.ugc.aweme.R;
import com.ss.android.ugc.bytex.async.stack.broken_chain.CallbackRunnable;
import io.reactivex.Observable;
import io.reactivex.ObservableEmitter;
import io.reactivex.ObservableOnSubscribe;
import io.reactivex.functions.BiFunction;
import java.lang.ref.WeakReference;
import java.util.ArrayList;
import java.util.Iterator;
import java.util.List;
import java.util.Map;
import kotlin.Pair;
import kotlin.collections.CollectionsKt___CollectionsKt;
import kotlin.jvm.functions.Function1;
import kotlin.jvm.internal.AFLambdaS355S0000000_3;
import kotlin.jvm.internal.Intrinsics;
import t.TimonTransmit;

/* loaded from: classes34.dex */
public final class ExtShareEnhancePanel implements InterfaceC1824506yW<Object> {
    public static final /* synthetic */ int h = 0;
    public RecyclerView a;
    public TextView b;
    public View c;
    public DouyinLoadingLayout d;
    public C849740XEz e;
    public boolean f;
    public final C1788106se g = new C1788106se();

    @Override // X.InterfaceC1824506yW
    public final void onDetached() {
        this.a = null;
        this.e = null;
    }

    public static final class MixDataProvider implements InterfaceC1788506si {
        public final WeakReference<Context> LIZ;

        @Override // X.InterfaceC1788506si
        public final Observable<List<C1788006sd>> LIZ() {
            Observable observableZip = Observable.zip(new RecentContactUserList().LIZ(), new ThirdPartDataProvider(this.LIZ).LIZ(), new BiFunction() { // from class: X.06sk
                @Override // io.reactivex.functions.BiFunction
                public final Object apply(Object obj, Object obj2) {
                    List userList = (List) obj;
                    List thirdPartList = (List) obj2;
                    Intrinsics.checkNotNullParameter(userList, "userList");
                    Intrinsics.checkNotNullParameter(thirdPartList, "thirdPartList");
                    ArrayList arrayList = new ArrayList();
                    Iterator it = thirdPartList.iterator();
                    while (true) {
                        if (!it.hasNext()) {
                            break;
                        }
                        Object next = it.next();
                        if (Intrinsics.areEqual(((C1788006sd) next).LIZ, "share_to_story")) {
                            if (next != null) {
                                arrayList.add(next);
                            }
                        }
                    }
                    Iterator it2 = thirdPartList.iterator();
                    while (true) {
                        if (!it2.hasNext()) {
                            break;
                        }
                        Object next2 = it2.next();
                        if (Intrinsics.areEqual(((C1788006sd) next2).LIZ, "weixin")) {
                            if (next2 != null) {
                                arrayList.add(next2);
                            }
                        }
                    }
                    Iterator it3 = thirdPartList.iterator();
                    while (true) {
                        if (!it3.hasNext()) {
                            break;
                        }
                        Object next3 = it3.next();
                        if (Intrinsics.areEqual(((C1788006sd) next3).LIZ, "qq")) {
                            if (next3 != null) {
                                arrayList.add(next3);
                            }
                        }
                    }
                    arrayList.addAll(userList);
                    return arrayList;
                }
            });
            C1637570sbg c1637570sbg = RxUtil.LIZ;
            Observable<List<C1788006sd>> observableOnErrorReturn = observableZip.compose(new C945080aal()).onErrorReturn(new AFunctionS439S0100000_3((Function1) AFLambdaS355S0000000_3.get$arr$(394), 21));
            Intrinsics.checkNotNullExpressionValue(observableOnErrorReturn, "onErrorReturn(...)");
            return observableOnErrorReturn;
        }

        public MixDataProvider(WeakReference<Context> contextRef) {
            Intrinsics.checkNotNullParameter(contextRef, "contextRef");
            this.LIZ = contextRef;
        }
    }

    public static final class RecentContactUserList implements InterfaceC1788506si {
        @Override // X.InterfaceC1788506si
        public final Observable<List<C1788006sd>> LIZ() {
            Observable observableCreate = Observable.create(new ObservableOnSubscribe() { // from class: X.06xz
                @Override // io.reactivex.ObservableOnSubscribe
                public final void subscribe(final ObservableEmitter<List<C1788006sd>> it) {
                    Intrinsics.checkNotNullParameter(it, "it");
                    C1606010rmm.LIZIZ.user().loadRecentContact(25, new InterfaceC20610315e6() { // from class: X.06xy
                        @Override // X.InterfaceC20610315e6
                        public final void onLoadError(Throwable th) {
                            ObservableEmitter<List<C1788006sd>> observableEmitter = it;
                            if (th == null) {
                                th = new Throwable();
                            }
                            observableEmitter.onError(th);
                        }

                        @Override // X.InterfaceC20610315e6
                        public final void onLoadSuccess(List<C1585380rFV> list) {
                            InterfaceC1162704Zy<InterfaceC1144304Sw<Pair<Fragment, FragmentManager>>> interfaceC1162704ZyLl1;
                            InterfaceC1144304Sw<Pair<Fragment, FragmentManager>> value;
                            Pair<Fragment, FragmentManager> pair;
                            Fragment first;
                            ArrayList arrayList = new ArrayList();
                            if (list != null && (!list.isEmpty())) {
                                for (C1585380rFV c1585380rFV : list) {
                                    if (c1585380rFV.LJI != null || c1585380rFV.LJFF != null) {
                                        ImageModel imageModel = (ImageModel) ModelUtilsKt.LIZ(ImageModel.class, c1585380rFV.LJI);
                                        String str = c1585380rFV.LJFF;
                                        if (str == null) {
                                            str = "";
                                        }
                                        arrayList.add(new C1788006sd("to_user", imageModel, str, c1585380rFV, true, -1, 2, null));
                                    }
                                }
                            }
                            if (arrayList.size() >= 25) {
                                String strLJJIII = C1621630sBy.LJJIII(R.string.__res_0x7f11947b);
                                Intrinsics.checkNotNullExpressionValue(strLJJIII, "getString(...)");
                                arrayList.add(new C1787906sc("chat_merge", strLJJIII, Integer.valueOf(R.drawable.__res_0x7f086b95)));
                            }
                            it.onNext(arrayList);
                            it.onComplete();
                            RoomContext roomContextLIZLLL = C04YG.LIZLLL(RoomContext.R9, null, 0L, 3);
                            if (roomContextLIZLLL != null && (interfaceC1162704ZyLl1 = roomContextLIZLLL.Ll1()) != null && (value = interfaceC1162704ZyLl1.getValue()) != null && (pair = value.get()) != null && (first = pair.getFirst()) != null) {
                                C1606010rmm.LIZIZ.user().fetchActiveStatusList(first, list);
                            }
                            ALogger.i("ExtShareEnhancePanel", "recent user ok.");
                        }
                    });
                }
            });
            C1637570sbg c1637570sbg = RxUtil.LIZ;
            Observable<List<C1788006sd>> observableOnErrorReturn = observableCreate.compose(new C945080aal()).onErrorReturn(new AFunctionS439S0100000_3((Function1) AFLambdaS355S0000000_3.get$arr$(395), 21));
            Intrinsics.checkNotNullExpressionValue(observableOnErrorReturn, "onErrorReturn(...)");
            return observableOnErrorReturn;
        }
    }

    public static final class ThirdPartDataProvider implements InterfaceC1788506si {
        public final WeakReference<Context> LIZ;

        @Override // X.InterfaceC1788506si
        public final Observable<List<C1788006sd>> LIZ() {
            String str;
            String strReplaceBrand;
            InterfaceC1162204Zt<Room> room;
            Context context = this.LIZ.get();
            ArrayList arrayList = new ArrayList();
            Room value = null;
            RoomContext roomContextLIZLLL = C04YG.LIZLLL(RoomContext.R9, null, 0L, 3);
            if (roomContextLIZLLL != null && (room = roomContextLIZLLL.getRoom()) != null) {
                value = room.getValue();
            }
            Map mapLIZ = C1796606u1.LIZ(value);
            if (C1782906ro.LIZ() && mapLIZ != null && (str = (String) mapLIZ.get("ShareStory")) != null && str.equals(ProfileManager.VERSION)) {
                IMiddlewareHostApp iMiddlewareHostApp = (IMiddlewareHostApp) ServiceManager.getService(IMiddlewareHostApp.class);
                if (iMiddlewareHostApp == null || (strReplaceBrand = iMiddlewareHostApp.replaceBrand(R.string.__res_0x7f11af4c)) == null) {
                    strReplaceBrand = "转发日常";
                }
                arrayList.add(new C1787906sc("share_to_story", strReplaceBrand, Integer.valueOf(R.drawable.__res_0x7f086b8a)));
            }
            String strLJJIII = C1621630sBy.LJJIII(R.string.__res_0x7f119449);
            Intrinsics.checkNotNullExpressionValue(strLJJIII, "getString(...)");
            arrayList.add(new C1787906sc("chat_merge", strLJJIII, Integer.valueOf(R.drawable.__res_0x7f086b9e)));
            if (C0HJN.LIZIZ(context, "com.tencent.mm")) {
                String strLJJIII2 = C1621630sBy.LJJIII(R.string.__res_0x7f11b14e);
                Intrinsics.checkNotNullExpressionValue(strLJJIII2, "getString(...)");
                arrayList.add(new C1787906sc("weixin", strLJJIII2, Integer.valueOf(R.drawable.__res_0x7f086ba1)));
                String strLJJIII3 = C1621630sBy.LJJIII(R.string.__res_0x7f11b14f);
                Intrinsics.checkNotNullExpressionValue(strLJJIII3, "getString(...)");
                arrayList.add(new C1787906sc("weixin_moments", strLJJIII3, Integer.valueOf(R.drawable.__res_0x7f086ba2)));
            }
            String strLJJIII4 = C1621630sBy.LJJIII(R.string.__res_0x7f11a6d9);
            Intrinsics.checkNotNullExpressionValue(strLJJIII4, "getString(...)");
            arrayList.add(new C1787906sc("link", strLJJIII4, Integer.valueOf(R.drawable.__res_0x7f086b8d)));
            if (C0HJN.LIZIZ(context, "com.tencent.mobileqq")) {
                String strLJJIII5 = C1621630sBy.LJJIII(R.string.__res_0x7f11b14c);
                Intrinsics.checkNotNullExpressionValue(strLJJIII5, "getString(...)");
                arrayList.add(new C1787906sc("qq", strLJJIII5, Integer.valueOf(R.drawable.__res_0x7f086b99)));
                String strLJJIII6 = C1621630sBy.LJJIII(R.string.__res_0x7f11b14d);
                Intrinsics.checkNotNullExpressionValue(strLJJIII6, "getString(...)");
                arrayList.add(new C1787906sc("qzone", strLJJIII6, Integer.valueOf(R.drawable.__res_0x7f086b9a)));
            }
            if (C0HJN.LIZIZ(context, "com.sina.weibo")) {
                String strLJJIII7 = C1621630sBy.LJJIII(R.string.__res_0x7f11b150);
                Intrinsics.checkNotNullExpressionValue(strLJJIII7, "getString(...)");
                arrayList.add(new C1787906sc("weibo", strLJJIII7, Integer.valueOf(R.drawable.__res_0x7f086ba4)));
            }
            String strLJJIII8 = C1621630sBy.LJJIII(R.string.__res_0x7f11a6db);
            Intrinsics.checkNotNullExpressionValue(strLJJIII8, "getString(...)");
            arrayList.add(new C1787906sc("qr_code", strLJJIII8, Integer.valueOf(R.drawable.__res_0x7f086b9b)));
            Observable observableJust = Observable.just(CollectionsKt___CollectionsKt.toList(arrayList));
            C1637570sbg c1637570sbg = RxUtil.LIZ;
            Observable<List<C1788006sd>> observableOnErrorReturn = observableJust.compose(new C945080aal()).onErrorReturn(new AFunctionS439S0100000_3((Function1) AFLambdaS355S0000000_3.get$arr$(396), 21));
            Intrinsics.checkNotNullExpressionValue(observableOnErrorReturn, "onErrorReturn(...)");
            return observableOnErrorReturn;
        }

        public ThirdPartDataProvider(WeakReference<Context> contextRef) {
            Intrinsics.checkNotNullParameter(contextRef, "contextRef");
            this.LIZ = contextRef;
        }
    }

    @Override // X.InterfaceC1824506yW
    public final View createItemView(ViewGroup parentView, float f, InterfaceC1822606yD interfaceC1822606yD) throws Throwable {
        TextView textView;
        RecyclerView recyclerView;
        View viewCom_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById;
        Intrinsics.checkNotNullParameter(parentView, "parentView");
        View viewCom_ss_android_ugc_aweme_lancet_ViewInflateLancet_inflate = GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ViewInflateLancet_inflate(LayoutInflater.from(parentView.getContext()), R.layout.__res_0x7f0d42f4, parentView, false);
        DouyinLoadingLayout douyinLoadingLayout = null;
        if (viewCom_ss_android_ugc_aweme_lancet_ViewInflateLancet_inflate != null) {
            textView = (TextView) GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById(viewCom_ss_android_ugc_aweme_lancet_ViewInflateLancet_inflate, R.id.a3z);
        } else {
            textView = null;
        }
        this.b = textView;
        if (viewCom_ss_android_ugc_aweme_lancet_ViewInflateLancet_inflate != null) {
            recyclerView = (RecyclerView) GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById(viewCom_ss_android_ugc_aweme_lancet_ViewInflateLancet_inflate, R.id.a3u);
        } else {
            recyclerView = null;
        }
        this.a = recyclerView;
        if (viewCom_ss_android_ugc_aweme_lancet_ViewInflateLancet_inflate != null) {
            viewCom_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById = GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById(viewCom_ss_android_ugc_aweme_lancet_ViewInflateLancet_inflate, R.id.h31);
        } else {
            viewCom_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById = null;
        }
        this.c = viewCom_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById;
        if (viewCom_ss_android_ugc_aweme_lancet_ViewInflateLancet_inflate != null) {
            douyinLoadingLayout = (DouyinLoadingLayout) GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById(viewCom_ss_android_ugc_aweme_lancet_ViewInflateLancet_inflate, R.id.h34);
        }
        this.d = douyinLoadingLayout;
        if (douyinLoadingLayout != null) {
            TimonTransmit.android_view_View_postDelayed(douyinLoadingLayout, new Runnable() { // from class: X.06sh
                public CallbackRunnable _d_p;

                @Override // java.lang.Runnable
                public final void run() {
                    DouyinLoadingLayout douyinLoadingLayout2;
                    ExtShareEnhancePanel extShareEnhancePanel = this.a;
                    if (!extShareEnhancePanel.f && (douyinLoadingLayout2 = extShareEnhancePanel.d) != null) {
                        douyinLoadingLayout2.LIZIZ();
                    }
                }
            }, 300L);
        }
        RecyclerView recyclerView2 = this.a;
        if (recyclerView2 != null) {
            recyclerView2.setLayoutManager(new LinearLayoutManager(recyclerView2.getContext(), 0, false));
            C849740XEz c849740XEz = new C849740XEz();
            c849740XEz.LLLLJI(C1788006sd.class, this.g);
            this.e = c849740XEz;
            RecyclerView recyclerView3 = this.a;
            if (recyclerView3 != null) {
                recyclerView3.setAdapter(c849740XEz);
            }
        }
        Intrinsics.checkNotNull(viewCom_ss_android_ugc_aweme_lancet_ViewInflateLancet_inflate);
        return viewCom_ss_android_ugc_aweme_lancet_ViewInflateLancet_inflate;
    }

    /* JADX WARN: Removed duplicated region for block: B:39:0x0108  */
    /* JADX WARN: Removed duplicated region for block: B:42:0x010f  */
    /* JADX WARN: Removed duplicated region for block: B:67:? A[RETURN, SYNTHETIC] */
    @Override // X.InterfaceC1824506yW
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct add '--show-bad-code' argument
    */
    public final void bindData(java.lang.ref.WeakReference<X.InterfaceC1788906sm> r18, java.lang.Object r19, android.view.View r20, int r21) {
        /*
            Method dump skipped, instructions count: 380
            To view this dump add '--comments-level debug' option
        */
        throw new UnsupportedOperationException("Method not decompiled: com.bytedance.android.livesdk.chatroom.viewmodule.toolbar.ext.ExtShareEnhancePanel.bindData(java.lang.ref.WeakReference, java.lang.Object, android.view.View, int):void");
    }
}

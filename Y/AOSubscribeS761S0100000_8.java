package Y;

import X.C0FQE;
import X.C194974119t;
import X.C1FCF;
import X.C2227308hI;
import X.C397360FbH;
import android.graphics.Bitmap;
import com.GlobalProxyLancet;
import com.bytedance.common.profilesdk.ProfileManager;
import com.bytedance.common.utility.BitmapUtils;
import com.bytedance.ies.ugc.appcontext.AppContextManager;
import com.bytedance.lighten.core.Lighten;
import com.bytedance.lighten.core.LightenImageRequestBuilder;
import com.bytedance.lighten.core.listener.ImageLoadListener;
import com.bytedance.memoryx.StringBuilderCache;
import com.bytedance.qss.common.catcher.CatcherTrace;
import com.ss.android.ugc.aweme.base.model.UrlModel;
import com.ss.android.ugc.aweme.friends.viewmodel.RawFamiliarFriendsViewModel;
import com.ss.android.ugc.aweme.im.sdk.group.viewmodel.ActiveStatusFriendViewModel;
import com.ss.android.ugc.aweme.im.service.model.IMContact;
import com.ss.android.ugc.aweme.im.service.model.IMUser;
import com.ss.android.ugc.aweme.usercenter.internal.logic.query.DynamicQueryTask;
import com.ss.android.ugc.aweme.utils.GsonProvider;
import com.ss.android.ugc.tools.utils.FileUtils;
import io.reactivex.ObservableEmitter;
import io.reactivex.ObservableOnSubscribe;
import java.io.File;
import java.io.FileOutputStream;
import java.io.OutputStreamWriter;
import java.util.ArrayList;
import java.util.Iterator;
import java.util.List;
import kotlin.Unit;
import kotlin.collections.CollectionsKt__IterablesKt;
import kotlin.io.CloseableKt;
import kotlin.jvm.internal.Intrinsics;
import kotlin.jvm.internal.TypeIntrinsics;

/* loaded from: classes54.dex */
public class AOSubscribeS761S0100000_8 implements ObservableOnSubscribe {
    public final int $t;
    public Object l0;

    @Override // io.reactivex.ObservableOnSubscribe
    public final void subscribe(ObservableEmitter<Object> observableEmitter) throws Throwable {
        switch (this.$t) {
            case 0:
                subscribe$0(this, observableEmitter);
                break;
            case 1:
                subscribe$1(this, observableEmitter);
                break;
            case 2:
                subscribe$2(this, observableEmitter);
                break;
            case 3:
                subscribe$3(this, observableEmitter);
                break;
            case 4:
                subscribe$4(this, observableEmitter);
                break;
        }
    }

    public AOSubscribeS761S0100000_8(Object obj, int i) {
        this.$t = i;
        this.l0 = obj;
    }

    public static final void subscribe$2(AOSubscribeS761S0100000_8 aOSubscribeS761S0100000_8, final ObservableEmitter emitter) {
        Intrinsics.checkNotNullParameter(emitter, "emitter");
        Lighten.load(C2227308hI.LIZ((UrlModel) aOSubscribeS761S0100000_8.l0)).loadBitmap(new ImageLoadListener() { // from class: X.0FVn
            @Override // com.bytedance.lighten.core.listener.ImageLoadListener
            public final void onProgress(float f) {
            }

            @Override // com.bytedance.lighten.core.listener.ImageLoadListener
            public final void onCanceled() {
                emitter.onError(new RuntimeException("download cancel"));
            }

            @Override // com.bytedance.lighten.core.listener.ImageLoadListener
            public final void onFailed(Throwable th) {
                ObservableEmitter<File> observableEmitter = emitter;
                if (th == null) {
                    th = new RuntimeException("download failed");
                }
                observableEmitter.onError(th);
            }

            @Override // com.bytedance.lighten.core.listener.ImageLoadListener
            public final void onCompleted(Bitmap bitmap) {
                C1275970jCS.LIZ(bitmap);
                if (bitmap != null) {
                    String path = FileUtils.LJIIJJI(AppContextManager.INSTANCE.getApplicationContext()).getPath();
                    File file = new File(path, "qr_aigc_qr_creation.png");
                    if (file.exists()) {
                        GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_FileLancet_delete(file);
                    }
                    if (BitmapUtils.saveBitmapToSD(bitmap, path, "qr_aigc_qr_creation.png")) {
                        StringBuilder sb = StringBuilderCache.get();
                        sb.append(path);
                        sb.append('/');
                        sb.append("qr_aigc_qr_creation.png");
                        emitter.onNext(new File(StringBuilderCache.release(sb)));
                        emitter.onComplete();
                        return;
                    }
                }
                emitter.onError(new RuntimeException("copyFile failed"));
            }
        });
    }

    public static final void subscribe$3(AOSubscribeS761S0100000_8 aOSubscribeS761S0100000_8, ObservableEmitter it) {
        Intrinsics.checkNotNullParameter(it, "it");
        it.onNext(((DynamicQueryTask) aOSubscribeS761S0100000_8.l0).get());
        it.onComplete();
    }

    public static final void subscribe$4(AOSubscribeS761S0100000_8 aOSubscribeS761S0100000_8, final ObservableEmitter it) {
        Intrinsics.checkNotNullParameter(it, "it");
        String str = ((C1FCF) aOSubscribeS761S0100000_8.l0).LJI;
        if (str == null) {
            it.onError(new Throwable("iconUrl == null"));
            it.onComplete();
        } else {
            Intrinsics.checkNotNull(str);
            LightenImageRequestBuilder lightenImageRequestBuilderLoad = Lighten.load(str);
            lightenImageRequestBuilderLoad.bitmapConfig(Bitmap.Config.ARGB_8888);
            lightenImageRequestBuilderLoad.loadBitmap(new ImageLoadListener() { // from class: X.0FVU
                @Override // com.bytedance.lighten.core.listener.ImageLoadListener
                public final void onProgress(float f) {
                }

                @Override // com.bytedance.lighten.core.listener.ImageLoadListener
                public final void onCanceled() {
                    it.onError(new Throwable("downLoadIcon onCanceled"));
                    it.onComplete();
                }

                @Override // com.bytedance.lighten.core.listener.ImageLoadListener
                public final void onCompleted(Bitmap bitmap) {
                    C1275970jCS.LIZ(bitmap);
                    it.onNext(Unit.INSTANCE);
                    it.onComplete();
                }

                @Override // com.bytedance.lighten.core.listener.ImageLoadListener
                public final void onFailed(Throwable th) {
                    ObservableEmitter<Unit> observableEmitter = it;
                    if (th == null) {
                        th = new Throwable("downLoadIcon onFailed");
                    }
                    observableEmitter.onError(th);
                    it.onComplete();
                }
            });
        }
    }

    public static final void subscribe$0(AOSubscribeS761S0100000_8 aOSubscribeS761S0100000_8, ObservableEmitter it) throws Throwable {
        Intrinsics.checkNotNullParameter(it, "it");
        ((RawFamiliarFriendsViewModel) aOSubscribeS761S0100000_8.l0).jl1("文件缓存最近uid");
        ((RawFamiliarFriendsViewModel) aOSubscribeS761S0100000_8.l0).getClass();
        File fileBl1 = RawFamiliarFriendsViewModel.bl1();
        if (fileBl1 == null) {
            it.onComplete();
            return;
        }
        OutputStreamWriter outputStreamWriter = new OutputStreamWriter(new FileOutputStream(fileBl1));
        RawFamiliarFriendsViewModel rawFamiliarFriendsViewModel = (RawFamiliarFriendsViewModel) aOSubscribeS761S0100000_8.l0;
        Throwable th = null;
        try {
            outputStreamWriter.write(GsonProvider.CC.get().getGson().toJson(rawFamiliarFriendsViewModel.g));
            CloseableKt.closeFinally(outputStreamWriter, null);
        } catch (Throwable th2) {
            try {
                CatcherTrace.reportThrowable(th2, "c.s.a.u.aw.fri.vie1.RawFamiliarFriendsViewModel$dumpRecent$1", "sub1", "java/lang/Throwable", ProfileManager.VERSION);
            } catch (Throwable th3) {
                th = th3;
            }
            try {
                throw th2;
            } catch (Throwable th4) {
                th = th4;
                th = th2;
                CloseableKt.closeFinally(outputStreamWriter, th);
                throw th;
            }
        }
    }

    public static final void subscribe$1(AOSubscribeS761S0100000_8 aOSubscribeS761S0100000_8, ObservableEmitter observe) {
        Intrinsics.checkNotNullParameter(observe, "observe");
        String secUid = C0FQE.LIZIZ().getSecUid();
        ActiveStatusFriendViewModel activeStatusFriendViewModel = (ActiveStatusFriendViewModel) aOSubscribeS761S0100000_8.l0;
        C397360FbH.LJFF().getClass();
        List listLJ = C397360FbH.LJ("ActiveStatusFriendViewModel-fetchAllFriends");
        Intrinsics.checkNotNullExpressionValue(listLJ, "getAllFriends(...)");
        ArrayList arrayList = new ArrayList();
        for (Object obj : listLJ) {
            IMUser iMUser = (IMUser) obj;
            if (iMUser.getFollowStatus() == 2 && !Intrinsics.areEqual(iMUser.getSecUid(), secUid)) {
                arrayList.add(obj);
            }
        }
        List<IMUser> listAsMutableList = TypeIntrinsics.asMutableList(arrayList);
        activeStatusFriendViewModel.getClass();
        Intrinsics.checkNotNullParameter(listAsMutableList, "<set-?>");
        activeStatusFriendViewModel.x = listAsMutableList;
        ActiveStatusFriendViewModel activeStatusFriendViewModel2 = (ActiveStatusFriendViewModel) aOSubscribeS761S0100000_8.l0;
        List<String> list = activeStatusFriendViewModel2.u;
        ArrayList arrayList2 = new ArrayList();
        for (Object obj2 : list) {
            List<IMUser> list2 = activeStatusFriendViewModel2.x;
            ArrayList arrayList3 = new ArrayList(CollectionsKt__IterablesKt.collectionSizeOrDefault(list2, 10));
            Iterator<T> it = list2.iterator();
            while (it.hasNext()) {
                arrayList3.add(((IMContact) it.next()).getSecUid());
            }
            if (!arrayList3.contains(obj2)) {
                arrayList2.add(obj2);
            }
        }
        ActiveStatusFriendViewModel activeStatusFriendViewModel3 = (ActiveStatusFriendViewModel) aOSubscribeS761S0100000_8.l0;
        if (!arrayList2.isEmpty()) {
            C194974119t.LJIILLIIL().getClass();
            List<IMUser> listLJII = C194974119t.LJII("ActiveStatusFriendViewModel", null, arrayList2);
            Intrinsics.checkNotNullExpressionValue(listLJII, "findWithUidsOrSecUids(...)");
            activeStatusFriendViewModel3.getClass();
            activeStatusFriendViewModel3.y = listLJII;
        }
        ActiveStatusFriendViewModel activeStatusFriendViewModel4 = (ActiveStatusFriendViewModel) aOSubscribeS761S0100000_8.l0;
        List<String> list3 = activeStatusFriendViewModel4.v;
        ArrayList arrayList4 = new ArrayList();
        for (Object obj3 : list3) {
            List<IMUser> list4 = activeStatusFriendViewModel4.x;
            ArrayList arrayList5 = new ArrayList(CollectionsKt__IterablesKt.collectionSizeOrDefault(list4, 10));
            Iterator<T> it2 = list4.iterator();
            while (it2.hasNext()) {
                arrayList5.add(((IMContact) it2.next()).getSecUid());
            }
            if (!arrayList5.contains(obj3)) {
                arrayList4.add(obj3);
            }
        }
        ActiveStatusFriendViewModel activeStatusFriendViewModel5 = (ActiveStatusFriendViewModel) aOSubscribeS761S0100000_8.l0;
        if (!arrayList4.isEmpty()) {
            C194974119t.LJIILLIIL().getClass();
            List<IMUser> listLJII2 = C194974119t.LJII("ActiveStatusFriendViewModel", null, arrayList4);
            Intrinsics.checkNotNullExpressionValue(listLJII2, "findWithUidsOrSecUids(...)");
            activeStatusFriendViewModel5.getClass();
            activeStatusFriendViewModel5.z = listLJII2;
        }
        observe.onComplete();
    }
}

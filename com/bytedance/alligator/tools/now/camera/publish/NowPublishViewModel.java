package com.bytedance.alligator.tools.now.camera.publish;

import X.C0UK9;
import X.C1114880f0d;
import X.C1770710w4Q;
import X.C1771760w67;
import X.C1771850w6G;
import X.C1771900w6L;
import X.C1771910w6M;
import X.C1771950w6Q;
import X.C1771960w6R;
import X.C1771980w6T;
import X.C1771990w6U;
import X.C1772000w6V;
import X.C1772060w6b;
import X.C1772090w6e;
import X.C1772100w6f;
import X.C1772180w6n;
import X.C1772360w75;
import X.C1773010w88;
import X.C1795780wir;
import X.C730390SeA;
import X.C940680aTf;
import X.C942780aX3;
import X.InterfaceC1772210w6q;
import X.InterfaceC940690aTg;
import android.graphics.Bitmap;
import androidx.fragment.app.FragmentActivity;
import androidx.lifecycle.LiveData;
import androidx.lifecycle.MutableLiveData;
import androidx.lifecycle.ViewModel;
import com.bytedance.alligator.tools.now.camera.shoot.NowSourceType;
import com.bytedance.ies.nle.editor_jni.NLEEditor;
import com.bytedance.ies.nle.editor_jni.NLEModel;
import com.bytedance.keva.Keva;
import com.bytedance.memoryx.StringBuilderCache;
import com.ss.android.ugc.aweme.filter.FilterBean;
import com.ss.android.ugc.aweme.services.social.closefriends.IMomentCameraPublishViewModel;
import com.ss.android.ugc.aweme.services.social.closefriends.NowCameraRatio;
import java.util.ArrayList;
import java.util.List;
import java.util.Map;
import java.util.UUID;
import kotlin.Lazy;
import kotlin.LazyKt__LazyJVMKt;
import kotlin.Pair;
import kotlin.Unit;
import kotlin.collections.CollectionsKt__CollectionsKt;
import kotlin.coroutines.CoroutineContext;
import kotlin.jvm.functions.Function0;
import kotlin.jvm.functions.Function1;
import kotlin.jvm.internal.AFLambdaS333S0000000_35;
import kotlin.jvm.internal.ALambdaS611S0200000_35;
import kotlin.jvm.internal.Intrinsics;
import kotlin.jvm.internal.MutablePropertyReference1Impl;
import kotlin.jvm.internal.Reflection;
import kotlin.properties.ObservableProperty;
import kotlin.reflect.KProperty;
import kotlinx.coroutines.BuildersKt__Builders_commonKt;
import kotlinx.coroutines.CoroutineScope;
import kotlinx.coroutines.CoroutineScopeKt;
import kotlinx.coroutines.Dispatchers;
import kotlinx.coroutines.Job;
import kotlinx.coroutines.SupervisorKt;

/* loaded from: classes30.dex */
public final class NowPublishViewModel extends ViewModel implements CoroutineScope, IMomentCameraPublishViewModel {
    public static final C1771980w6T B;
    public static final /* synthetic */ KProperty<Object>[] C;
    public final MutableLiveData A;
    public int e;
    public C1772090w6e f;
    public NowPublishFileSaveHandler g;
    public NowPublishFileSaveHandler h;
    public boolean i;
    public C1114880f0d l;
    public final MutableLiveData<String> u;
    public final MutableLiveData v;
    public Pair<? extends List<Float>, Integer> w;
    public final MutableLiveData<Boolean> x;
    public final MutableLiveData<Boolean> y;
    public final MutableLiveData<Boolean> z;
    public final MutableLiveData<Boolean> a = new MutableLiveData<>();
    public final MutableLiveData<Boolean> b = new MutableLiveData<>();
    public final MutableLiveData<Boolean> c = new MutableLiveData<>();
    public String d = "";
    public final C1770710w4Q j = new C1770710w4Q();
    public final CoroutineContext k = Dispatchers.getMain().plus(SupervisorKt.SupervisorJob$default((Job) null, 1, (Object) null));

    /* renamed from: m, reason: collision with root package name */
    public final Lazy f5244m = LazyKt__LazyJVMKt.lazy(AFLambdaS333S0000000_35.get$arr$(20));
    public final MutableLiveData<Boolean> n = new MutableLiveData<>();
    public String o = "";
    public final MutableLiveData<Boolean> p = new MutableLiveData<>();
    public final MutableLiveData<Boolean> q = new MutableLiveData<>();
    public final MutableLiveData<Boolean> r = new MutableLiveData<>();
    public final MutableLiveData<Boolean> s = new MutableLiveData<>();

    /* renamed from: t, reason: collision with root package name */
    public final C1773010w88 f5245t = new ObservableProperty<NowSourceType>() { // from class: X.0w88
        @Override // kotlin.properties.ObservableProperty
        public final void afterChange(KProperty<?> property, NowSourceType nowSourceType, NowSourceType nowSourceType2) {
            Intrinsics.checkNotNullParameter(property, "property");
            StringBuilder sb = StringBuilderCache.get();
            sb.append("property: ");
            sb.append(property.getName());
            sb.append(", oldValue: ");
            sb.append(nowSourceType);
            sb.append(", newValue: ");
            sb.append(nowSourceType2);
            C1771850w6G.LJIIIIZZ(StringBuilderCache.release(sb));
        }
    };

    @Override // kotlinx.coroutines.CoroutineScope
    public final CoroutineContext getCoroutineContext() {
        return this.k;
    }

    @Override // com.ss.android.ugc.aweme.services.social.closefriends.IMomentCameraPublishViewModel
    public final LiveData getPublishBtnClickedLiveData() {
        return this.c;
    }

    public final NLEEditor al1() {
        C1114880f0d c1114880f0d = this.l;
        if (!(c1114880f0d instanceof C1114880f0d) || c1114880f0d == null) {
            return null;
        }
        return c1114880f0d.LIZIZ;
    }

    public final NowSourceType bl1() {
        return getValue(this, C[0]);
    }

    static {
        MutablePropertyReference1Impl mutablePropertyReference1Impl = new MutablePropertyReference1Impl(NowPublishViewModel.class, "sourceType", "getSourceType()Lcom/bytedance/alligator/tools/now/camera/shoot/NowSourceType;", 0);
        Reflection.mutableProperty1(mutablePropertyReference1Impl);
        C = new KProperty[]{mutablePropertyReference1Impl};
        B = new C1771980w6T();
    }

    public final boolean Ke() {
        NLEModel nLEModelLJIIIZ;
        NLEEditor nLEEditorAl1 = al1();
        if (nLEEditorAl1 == null || (nLEModelLJIIIZ = nLEEditorAl1.LJIIIZ()) == null || !(!C730390SeA.LJI(nLEModelLJIIIZ).isEmpty())) {
            return false;
        }
        return true;
    }

    public final NowCameraRatio Zk1() {
        Pair pair = (Pair) ((LiveData) this.f5244m.getValue()).getValue();
        if (pair != null) {
            return (NowCameraRatio) pair.getSecond();
        }
        return null;
    }

    @Override // androidx.lifecycle.ViewModel
    public final void onCleared() {
        Bitmap bitmap;
        super.onCleared();
        CoroutineScopeKt.cancel$default(this, null, 1, null);
        NowPublishFileSaveHandler nowPublishFileSaveHandler = this.g;
        if (nowPublishFileSaveHandler != null) {
            nowPublishFileSaveHandler.LIZ(false);
        }
        NowPublishFileSaveHandler nowPublishFileSaveHandler2 = this.h;
        if (nowPublishFileSaveHandler2 != null) {
            nowPublishFileSaveHandler2.LIZ(false);
        }
        C1772090w6e c1772090w6e = this.f;
        if (c1772090w6e != null && (bitmap = c1772090w6e.LIZLLL) != null && !bitmap.isRecycled()) {
            C1771850w6G.LJII("recycle publish preview bitmap");
            bitmap.recycle();
        }
        this.f = null;
    }

    /* JADX WARN: Type inference failed for: r0v16, types: [X.0w88] */
    public NowPublishViewModel() {
        MutableLiveData<String> mutableLiveData = new MutableLiveData<>("");
        this.u = mutableLiveData;
        this.v = mutableLiveData;
        this.w = new Pair<>(CollectionsKt__CollectionsKt.emptyList(), 0);
        MutableLiveData<Boolean> mutableLiveData2 = new MutableLiveData<>();
        this.x = mutableLiveData2;
        this.y = mutableLiveData2;
        MutableLiveData<Boolean> mutableLiveData3 = new MutableLiveData<>();
        this.z = mutableLiveData3;
        this.A = mutableLiveData3;
    }

    public final void Yk1(boolean z) {
        this.j.LIZ(z);
    }

    public final void dl1(Bitmap bitmap) {
        C1772090w6e c1772090w6eLIZ;
        Intrinsics.checkNotNullParameter(bitmap, "bitmap");
        C1772090w6e c1772090w6e = this.f;
        if (c1772090w6e != null) {
            c1772090w6eLIZ = C1772090w6e.LIZ(c1772090w6e, bitmap, null, bitmap.getWidth(), bitmap.getHeight(), 0, Zk1(), null, 66584375);
        } else {
            c1772090w6eLIZ = null;
        }
        this.f = c1772090w6eLIZ;
    }

    public final void el1(FragmentActivity fragmentActivity, Function0<Unit> onInterceptExchangePublish) {
        C1772090w6e c1772090w6e;
        boolean z;
        boolean z2;
        int i;
        Intrinsics.checkNotNullParameter(onInterceptExchangePublish, "onInterceptExchangePublish");
        if (fragmentActivity == null || (c1772090w6e = this.f) == null) {
            return;
        }
        this.c.postValue(Boolean.TRUE);
        NowSourceType nowSourceType = c1772090w6e.LIZJ;
        if (nowSourceType != null && !nowSourceType.isNormalUpload()) {
            StringBuilder sb = StringBuilderCache.get();
            sb.append("save beauty enable=$");
            sb.append(c1772090w6e.LIZIZ());
            C1771850w6G.LJII(StringBuilderCache.release(sb));
            Keva keva = C1771910w6M.LIZ;
            C1771910w6M.LIZ.storeBoolean("beauty_toggle", c1772090w6e.LIZIZ());
        }
        C1772180w6n c1772180w6n = C1772180w6n.LIZ;
        int i2 = c1772090w6e.LJIILLIIL;
        NowSourceType nowSourceType2 = c1772090w6e.LIZJ;
        if (nowSourceType2 != null && nowSourceType2.isNotes()) {
            z = true;
        } else {
            z = false;
        }
        Intrinsics.checkNotNullParameter(c1772180w6n, "<this>");
        C1772180w6n.LJI(i2, "last_choose_permission_in_one_process", z);
        C1772180w6n.LJI(i2, "last_time_publish_permission", z);
        this.i = true;
        NowPublishFileSaveHandler nowPublishFileSaveHandler = this.g;
        if (nowPublishFileSaveHandler != null) {
            if (this.j.LIZIZ()) {
                C1771850w6G.LJIIIIZZ("NowPublishViewModel-TAG: publishShootPhoto blocked, skip publish");
            } else {
                C1771850w6G.LJIIIIZZ("NowPublishViewModel-TAG: publishShootPhoto wait file ready");
                Yk1(true);
                List<NowSourceType> list = C1772100w6f.LIZ;
                NowSourceType nowSourceType3 = c1772090w6e.LIZJ;
                if ((nowSourceType3 != null && nowSourceType3.getFromUpload()) || c1772090w6e.LJIIL) {
                    nowPublishFileSaveHandler.LIZ(true);
                    nowPublishFileSaveHandler.LIZJ(c1772090w6e);
                }
                if (C1772360w75.LIZ.getBoolean("save_local_when_publish", true)) {
                    String str = C1771950w6Q.LIZ;
                    C1771950w6Q.LJIIIZ = new C1771960w6R(System.currentTimeMillis(), C1772100w6f.LIZIZ(c1772090w6e), C1772100w6f.LIZ(c1772090w6e), "auto");
                    C1772060w6b.LIZ.getClass();
                    C1772060w6b.LIZLLL(fragmentActivity, c1772090w6e, "download_with_publish");
                    fl1(this, fragmentActivity, c1772090w6e, true, null, 8);
                }
                BuildersKt__Builders_commonKt.launch$default(this, Dispatchers.getMain().getImmediate(), null, new NowPublishViewModel$publishShootPhoto$1(nowPublishFileSaveHandler, this, c1772090w6e, fragmentActivity, onInterceptExchangePublish, null), 2, null);
            }
        }
        C1772060w6b.LIZ.getClass();
        C942780aX3 c942780aX3 = new C942780aX3();
        String string = C0UK9.LIZ(c1772090w6e.LJIIIIZZ).toString();
        C940680aTf c940680aTf = InterfaceC940690aTg.LIZ;
        c942780aX3.LJ("zoom_type", string, c940680aTf);
        c942780aX3.LIZ(c1772090w6e.LIZIZ() ? 1 : 0, "is_beautify");
        c942780aX3.LJ("moment_type", C1772100w6f.LIZJ(c1772090w6e), c940680aTf);
        c942780aX3.LJ("content_source", C1772100w6f.LIZ(c1772090w6e), c940680aTf);
        c942780aX3.LJ("content_type", C1772100w6f.LIZIZ(c1772090w6e), c940680aTf);
        String str2 = "";
        c942780aX3.LJ("privacy_status", C1795780wir.LIZ().LJII().getVisiblePermissionDesc(c1772090w6e.LJIILLIIL, true, ""), c940680aTf);
        c942780aX3.LJ("pic_frame", "full", c940680aTf);
        c942780aX3.LJ("text_added", String.valueOf(c1772090w6e.LJIIL ? 1 : 0), c940680aTf);
        c942780aX3.LIZ(0, "is_direct_shoot");
        FilterBean filterBean = c1772090w6e.LJIILL;
        if (filterBean != null) {
            c942780aX3.LIZ(filterBean.getId(), "filter_id");
            c942780aX3.LIZLLL("filter_name", filterBean.getName());
        }
        c942780aX3.LIZ(C1795780wir.LIZ().getRelationService().LIZIZ(), "visible_num");
        NowSourceType nowSourceType4 = NowSourceType.ShootPicture;
        c942780aX3.LIZLLL("moment_publish_page", c1772090w6e.LJIJJLI);
        Keva keva2 = C1772360w75.LIZ;
        c942780aX3.LIZ(keva2.getBoolean("save_local_with_frame", false) ? 1 : 0, "is_moment_frame");
        c942780aX3.LIZ(keva2.getBoolean("save_local_when_publish", true) ? 1 : 0, "is_moment_auto_save");
        String strLJFF = C1795780wir.LIZ().getRelationService().LJFF(fragmentActivity);
        if (strLJFF.length() > 0) {
            z2 = true;
        } else {
            z2 = false;
        }
        if (z2) {
            c942780aX3.LIZLLL("my_notes_cell_publish", strLJFF);
        }
        NowSourceType nowSourceType5 = c1772090w6e.LIZJ;
        if (nowSourceType5 != null && nowSourceType5.isNormalMoment()) {
            if (c1772090w6e.LJIJI == NowCameraRatio.One2One) {
                i = 11;
            } else {
                i = 34;
            }
            c942780aX3.LIZ(i, "shoot_pic_size");
        }
        c942780aX3.LIZLLL("shoot_way", "close_friends_moment");
        C1795780wir.LIZ().getMobService().LIZ();
        C1772000w6V c1772000w6V = C1771990w6U.LIZIZ;
        String str3 = c1772000w6V.LIZ;
        if (str3 == null) {
            str3 = "";
        }
        c942780aX3.LIZLLL("moment_enter_method", str3);
        C1795780wir.LIZ().getMobService().LIZ();
        String str4 = c1772000w6V.LIZIZ;
        if (str4 != null) {
            str2 = str4;
        }
        c942780aX3.LIZLLL("moment_last_group_id", str2);
        Intrinsics.checkNotNull(c942780aX3);
        C1771760w67.LIZ(c942780aX3, fragmentActivity, null, c1772090w6e.LIZJ);
        InterfaceC1772210w6q relationService = C1795780wir.LIZ().getRelationService();
        Map<String, String> map = c942780aX3.LIZ;
        Intrinsics.checkNotNullExpressionValue(map, "builder(...)");
        C1771900w6L.LIZ("close_friends_moment_publish", relationService.LIZJ(fragmentActivity, map));
    }

    public final void cl1(FragmentActivity fragmentActivity, C1772090w6e c1772090w6e, boolean z) {
        String string;
        NowSourceType nowSourceType;
        NowSourceType nowSourceType2;
        boolean z2;
        this.f = c1772090w6e;
        if (z) {
            if (c1772090w6e != null) {
                z2 = true;
            } else {
                z2 = false;
            }
            this.r.setValue(Boolean.valueOf(z2));
        }
        if (c1772090w6e == null || (string = c1772090w6e.LIZ) == null) {
            string = UUID.randomUUID().toString();
            Intrinsics.checkNotNullExpressionValue(string, "toString(...)");
        }
        this.d = string;
        NowPublishFileSaveHandler nowPublishFileSaveHandler = this.g;
        if (nowPublishFileSaveHandler != null) {
            nowPublishFileSaveHandler.LIZ(false);
        }
        NowPublishFileSaveHandler nowPublishFileSaveHandler2 = this.h;
        if (nowPublishFileSaveHandler2 != null) {
            nowPublishFileSaveHandler2.LIZ(false);
        }
        NowPublishFileSaveHandler nowPublishFileSaveHandler3 = new NowPublishFileSaveHandler(this);
        StringBuilder sb = StringBuilderCache.get();
        sb.append("content file type ");
        NowSourceType nowSourceType3 = null;
        if (c1772090w6e != null) {
            nowSourceType = c1772090w6e.LIZJ;
        } else {
            nowSourceType = null;
        }
        sb.append(nowSourceType);
        C1771850w6G.LJIIIIZZ(StringBuilderCache.release(sb));
        nowPublishFileSaveHandler3.LIZJ(c1772090w6e);
        this.g = nowPublishFileSaveHandler3;
        NowPublishFileSaveHandler nowPublishFileSaveHandler4 = new NowPublishFileSaveHandler(this);
        StringBuilder sb2 = StringBuilderCache.get();
        sb2.append("content file type ");
        if (c1772090w6e != null) {
            nowSourceType3 = c1772090w6e.LIZJ;
        }
        sb2.append(nowSourceType3);
        C1771850w6G.LJIIIIZZ(StringBuilderCache.release(sb2));
        nowPublishFileSaveHandler4.LIZJ(c1772090w6e);
        this.h = nowPublishFileSaveHandler4;
        if (c1772090w6e != null && (nowSourceType2 = c1772090w6e.LIZJ) != null) {
            if (nowSourceType2 == NowSourceType.ShootPicture) {
                C1771960w6R c1771960w6R = new C1771960w6R(System.currentTimeMillis(), "multi_photo", "shoot", 8);
                String str = C1771950w6Q.LIZ;
                C1771950w6Q.LJFF(c1771960w6R);
                C1771950w6Q.LJ(c1771960w6R);
            } else {
                if (!((ArrayList) C1772100w6f.LIZIZ).contains(nowSourceType2)) {
                    return;
                }
                C1771960w6R c1771960w6R2 = new C1771960w6R(System.currentTimeMillis(), "multi_photo", "upload", 8);
                String str2 = C1771950w6Q.LIZ;
                C1771950w6Q.LJFF(c1771960w6R2);
                C1771950w6Q.LJ(c1771960w6R2);
            }
            C1772060w6b c1772060w6b = C1772060w6b.LIZ;
            int i = c1772090w6e.LJIILLIIL;
            String str3 = this.o;
            c1772060w6b.getClass();
            C1772060w6b.LJ(fragmentActivity, c1772090w6e, i, str3);
        }
    }

    public static void fl1(NowPublishViewModel nowPublishViewModel, FragmentActivity activity, C1772090w6e shootResult, boolean z, Function1 function1, int i) {
        boolean z2 = z;
        if ((i & 4) != 0) {
            z2 = false;
        }
        if ((i & 8) != 0) {
            function1 = null;
        }
        nowPublishViewModel.getClass();
        Intrinsics.checkNotNullParameter(activity, "activity");
        Intrinsics.checkNotNullParameter(shootResult, "shootResult");
        NowSourceType nowSourceType = shootResult.LIZJ;
        if (nowSourceType != null && nowSourceType.isNotes()) {
            return;
        }
        ALambdaS611S0200000_35 aLambdaS611S0200000_35 = new ALambdaS611S0200000_35(nowPublishViewModel, (NowPublishViewModel) function1, (Function1<? super Boolean, Unit>) 0);
        boolean z3 = C1772360w75.LIZ.getBoolean("save_local_with_frame", false);
        NowPublishFileSaveHandler nowPublishFileSaveHandler = nowPublishViewModel.h;
        if (nowPublishFileSaveHandler == null) {
            return;
        }
        List<NowSourceType> list = C1772100w6f.LIZ;
        NowSourceType nowSourceType2 = shootResult.LIZJ;
        if ((nowSourceType2 != null && nowSourceType2.getFromUpload()) || shootResult.LJIIL) {
            nowPublishFileSaveHandler.LIZ(true);
            nowPublishFileSaveHandler.LIZJ(nowPublishViewModel.f);
        }
        BuildersKt__Builders_commonKt.launch$default(nowPublishViewModel, null, null, new NowPublishViewModel$savePhotoToLocal$1(nowPublishFileSaveHandler, aLambdaS611S0200000_35, activity, z2, shootResult, z3, null), 3, null);
    }
}

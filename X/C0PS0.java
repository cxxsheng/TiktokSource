package X;

import Y.AActionS579S0100000_15;
import androidx.lifecycle.LifecycleOwner;
import com.bytedance.android.live.core.log.ALogger;
import com.bytedance.android.live.core.utils.rxutils.RxUtilKt;
import com.bytedance.android.live.ktv.common.util.KtvSettingHelper;
import com.bytedance.android.live.multilink.ktv.SongUniqueInfo;
import com.bytedance.android.live.user.IMiddlewareUserService;
import com.bytedance.android.live.utility.ServiceManager;
import com.bytedance.android.livesdk.message.model.MusicPanel;
import com.bytedance.memoryx.StringBuilderCache;
import io.reactivex.disposables.CompositeDisposable;
import io.reactivex.disposables.Disposable;
import io.reactivex.functions.Consumer;
import java.util.ArrayList;
import java.util.List;
import kotlin.collections.CollectionsKt___CollectionsKt;
import kotlin.jvm.internal.AFLambdaS390S0000000_32;
import kotlin.jvm.internal.Intrinsics;
import kotlin.jvm.internal.PropertyReference1Impl;
import kotlin.jvm.internal.Reflection;
import kotlin.reflect.KProperty;

/* renamed from: X.0PS0, reason: invalid class name */
/* loaded from: classes8.dex */
public class C0PS0 extends C1627510sLS {
    public static final /* synthetic */ KProperty<Object>[] f;
    public final CompositeDisposable b;
    public final C951570alE c;
    public final C951570alE d;
    public final C951570alE e;

    public final InterfaceC1162204Zt<List<MusicPanel>> Zk1() {
        return (InterfaceC1162204Zt) this.c.LIZ(this, f[0]);
    }

    public final List<MusicPanel> al1() {
        return Zk1().getValue();
    }

    public final InterfaceC1162204Zt<List<MusicPanel>> el1() {
        return (InterfaceC1162204Zt) this.d.LIZ(this, f[1]);
    }

    public final List<MusicPanel> fl1() {
        return el1().getValue();
    }

    public final InterfaceC1162204Zt<List<SongUniqueInfo>> gl1() {
        return (InterfaceC1162204Zt) this.e.LIZ(this, f[2]);
    }

    public final List<SongUniqueInfo> hl1() {
        return gl1().getValue();
    }

    static {
        PropertyReference1Impl propertyReference1Impl = new PropertyReference1Impl(C0PS0.class, "ktvOrderedSongList", "getKtvOrderedSongList()Lcom/bytedance/live/datacontext/IMutableNonNull;", 0);
        Reflection.property1(propertyReference1Impl);
        PropertyReference1Impl propertyReference1Impl2 = new PropertyReference1Impl(C0PS0.class, "ktvSingSongList", "getKtvSingSongList()Lcom/bytedance/live/datacontext/IMutableNonNull;", 0);
        Reflection.property1(propertyReference1Impl2);
        PropertyReference1Impl propertyReference1Impl3 = new PropertyReference1Impl(C0PS0.class, "ktvSongUniqueInfoList", "getKtvSongUniqueInfoList()Lcom/bytedance/live/datacontext/IMutableNonNull;", 0);
        Reflection.property1(propertyReference1Impl3);
        f = new KProperty[]{propertyReference1Impl, propertyReference1Impl2, propertyReference1Impl3};
    }

    public final List<SongUniqueInfo> bl1() {
        List<SongUniqueInfo> value = gl1().getValue();
        ArrayList arrayList = new ArrayList();
        for (Object obj : value) {
            if (!((SongUniqueInfo) obj).isPublic()) {
                arrayList.add(obj);
            }
        }
        return arrayList;
    }

    public final MusicPanel cl1() {
        MusicPanel musicPanel = (MusicPanel) CollectionsKt___CollectionsKt.firstOrNull((List) fl1());
        if (musicPanel != null) {
            C0PV9.LIZ.getClass();
            if (C0PV9.LIZ() && C0PV9.LIZLLL(musicPanel.getMusic())) {
                return null;
            }
            return musicPanel;
        }
        return musicPanel;
    }

    public final List<SongUniqueInfo> dl1() {
        List<SongUniqueInfo> value = gl1().getValue();
        ArrayList arrayList = new ArrayList();
        for (Object obj : value) {
            if (((SongUniqueInfo) obj).isPublic()) {
                arrayList.add(obj);
            }
        }
        return arrayList;
    }

    public C0PS0() throws Throwable {
        CompositeDisposable compositeDisposable = new CompositeDisposable();
        this.b = compositeDisposable;
        Disposable disposableSubscribe = Yk1().subscribe(new AActionS579S0100000_15(this, 10));
        if (disposableSubscribe != null) {
            RxUtilKt.LIZIZ(disposableSubscribe, compositeDisposable);
        }
        this.c = C1606420rnR.LIZ(this, new ArrayList(), AFLambdaS390S0000000_32.get$arr$(332));
        this.d = C1606420rnR.LIZ(this, new ArrayList(), AFLambdaS390S0000000_32.get$arr$(332));
        this.e = C1606420rnR.LIZ(this, new ArrayList(), AFLambdaS390S0000000_32.get$arr$(332));
    }

    public final List<SongUniqueInfo> il1() {
        List<SongUniqueInfo> value = gl1().getValue();
        ArrayList arrayList = new ArrayList();
        for (Object obj : value) {
            String userId = ((SongUniqueInfo) obj).getUserId();
            String currentUserIdStr = ((IMiddlewareUserService) ServiceManager.LJIIJ(IMiddlewareUserService.class)).user().getCurrentUserIdStr();
            currentUserIdStr.toString();
            if (Intrinsics.areEqual(userId, currentUserIdStr)) {
                arrayList.add(obj);
            }
        }
        return arrayList;
    }

    public final void nl1(List<MusicPanel> list) {
        Intrinsics.checkNotNullParameter(list, "list");
        if (((Boolean) KtvSettingHelper.LJIJJ.getValue()).booleanValue()) {
            if (!isCleared()) {
                el1().setValue(list);
                return;
            }
            return;
        }
        el1().setValue(list);
    }

    public final void ol1(List<SongUniqueInfo> list) {
        Intrinsics.checkNotNullParameter(list, "list");
        if (((Boolean) KtvSettingHelper.LJIJJ.getValue()).booleanValue()) {
            if (!isCleared()) {
                gl1().setValue(list);
                return;
            }
            return;
        }
        gl1().setValue(list);
    }

    public final void ml1(List<MusicPanel> list) {
        Intrinsics.checkNotNullParameter(list, "list");
        StringBuilder sb = StringBuilderCache.get();
        sb.append("updateKtvOrderedSongList ;; list.size == ");
        sb.append(list.size());
        ALogger.i("OrderedSongDataContext", StringBuilderCache.release(sb));
        if (((Boolean) KtvSettingHelper.LJIJJ.getValue()).booleanValue()) {
            if (!isCleared()) {
                Zk1().setValue(list);
                return;
            }
            return;
        }
        Zk1().setValue(list);
    }

    public final Disposable jl1(LifecycleOwner lifecycleOwner, boolean z, Consumer<List<MusicPanel>> observer) {
        Intrinsics.checkNotNullParameter(observer, "observer");
        if (lifecycleOwner != null) {
            if (z) {
                return ((InterfaceC918970Zue) RxUtilKt.LJ(Zk1().onValueChanged()).as(C1634230sWI.LJFF(lifecycleOwner))).LIZ(observer);
            }
            return ((InterfaceC918970Zue) Zk1().onValueChanged().as(C1634230sWI.LJFF(lifecycleOwner))).LIZ(observer);
        }
        if (z) {
            return RxUtilKt.LJ(Zk1().onValueChanged()).subscribe(observer);
        }
        return Zk1().onValueChanged().subscribe(observer);
    }

    public final Disposable kl1(LifecycleOwner lifecycleOwner, boolean z, Consumer<List<MusicPanel>> observer) {
        Intrinsics.checkNotNullParameter(observer, "observer");
        if (lifecycleOwner != null) {
            if (z) {
                return ((InterfaceC918970Zue) RxUtilKt.LJ(el1().onValueChanged()).as(C1634230sWI.LJFF(lifecycleOwner))).LIZ(observer);
            }
            return ((InterfaceC918970Zue) el1().onValueChanged().as(C1634230sWI.LJFF(lifecycleOwner))).LIZ(observer);
        }
        if (z) {
            return RxUtilKt.LJ(el1().onValueChanged()).subscribe(observer);
        }
        return el1().onValueChanged().subscribe(observer);
    }

    public final Disposable ll1(LifecycleOwner lifecycleOwner, boolean z, Consumer<List<SongUniqueInfo>> observer) {
        Intrinsics.checkNotNullParameter(observer, "observer");
        if (lifecycleOwner != null) {
            if (z) {
                return ((InterfaceC918970Zue) RxUtilKt.LJ(gl1().onValueChanged()).as(C1634230sWI.LJFF(lifecycleOwner))).LIZ(observer);
            }
            return ((InterfaceC918970Zue) gl1().onValueChanged().as(C1634230sWI.LJFF(lifecycleOwner))).LIZ(observer);
        }
        if (z) {
            return RxUtilKt.LJ(gl1().onValueChanged()).subscribe(observer);
        }
        return gl1().onValueChanged().subscribe(observer);
    }
}

package X;

import O.O;
import Y.AConsumerS130S0100000_43;
import Y.AObjectS332S0100000_43;
import Y.AObjectS521S0100000_43;
import Y.ARunnableS2S0201100_43;
import android.text.TextUtils;
import android.view.SurfaceView;
import android.view.TextureView;
import androidx.lifecycle.MutableLiveData;
import com.GlobalProxyLancet;
import com.bytedance.android.live.core.log.ALogger;
import com.bytedance.android.live.core.monitor.LiveTracingMonitorKt;
import com.bytedance.android.live.core.utils.rxutils.RxUtil;
import com.bytedance.android.live.revenue.model.extension.IRoomLinkExt;
import com.bytedance.android.live.revenue.model.extension.main.IMainRoomLinkExt;
import com.bytedance.android.live.revenuelink.rtc.RtcAudioScene;
import com.bytedance.android.livesdk.link.model.IMultiChannelInfo;
import com.bytedance.android.livesdk.link.model.bridge.IMultiChannelInfoBridge;
import com.bytedance.android.livesdk.revenue.service.livecore.IConfig;
import com.bytedance.android.livesdkapi.depend.model.live.IRoom;
import com.bytedance.common.profilesdk.ProfileManager;
import com.bytedance.memoryx.StringBuilderCache;
import com.bytedance.mt.protector.impl.JSONObjectProtectorUtils;
import com.bytedance.qmi.handler.base.QmiHandler;
import com.bytedance.qss.common.catcher.CatcherTrace;
import com.bytedance.scene.Scene;
import com.ss.android.ugc.bytex.async.stack.TransmitHandler;
import com.xiaomi.mipush.sdk.MiPushCommandMessage;
import io.reactivex.Observable;
import io.reactivex.disposables.Disposable;
import java.io.PrintWriter;
import java.io.StringWriter;
import java.lang.ref.WeakReference;
import java.nio.ByteBuffer;
import java.util.ArrayList;
import java.util.Arrays;
import java.util.HashMap;
import java.util.HashSet;
import java.util.Iterator;
import java.util.LinkedHashMap;
import java.util.List;
import java.util.Map;
import java.util.Set;
import java.util.concurrent.CopyOnWriteArrayList;
import java.util.concurrent.TimeUnit;
import kotlin.Lazy;
import kotlin.LazyKt__LazyJVMKt;
import kotlin.Pair;
import kotlin.Unit;
import kotlin.collections.CollectionsKt__IterablesKt;
import kotlin.collections.CollectionsKt___CollectionsKt;
import kotlin.jvm.functions.Function1;
import kotlin.jvm.internal.Intrinsics;
import kotlin.jvm.internal.Reflection;
import kotlin.properties.ReadOnlyProperty;
import kotlin.reflect.KProperty;
import kotlin.text.StringsKt__StringsJVMKt;
import org.json.JSONException;
import org.json.JSONObject;

/* renamed from: X.16yR, reason: invalid class name and case insensitive filesystem */
/* loaded from: classes39.dex */
public final class C20991216yR extends C0P70 implements InterfaceC20923716nY {
    public String A;
    public final Lazy B;
    public final IRoom b;
    public InterfaceC20991516yU c;
    public InterfaceC20993116yk d;
    public InterfaceC20989816yD e;
    public final CopyOnWriteArrayList<InterfaceC20991816yX> f;
    public Disposable g;
    public final TransmitHandler h;
    public final C20991316yS i;
    public boolean j;
    public boolean k;
    public boolean l;

    /* renamed from: m, reason: collision with root package name */
    public boolean f4345m;
    public boolean n;
    public boolean o;
    public boolean p;
    public long q;
    public final C0P6L r;
    public InterfaceC20944716qw s;

    /* renamed from: t, reason: collision with root package name */
    public final HashSet<String> f4346t;
    public final C20991416yT u;
    public final ArrayList<C0PA4> v;
    public Integer w;
    public String x;
    public String y;
    public final C20988516y0 z;

    @Override // X.InterfaceC20923716nY
    public boolean LJJIII() {
        return this.o;
    }

    @Override // X.InterfaceC20923716nY
    public boolean LLILII() {
        return this.j;
    }

    @Override // X.InterfaceC20923716nY
    public InterfaceC20905016kX LLJILLL() {
        return this.z;
    }

    @Override // X.InterfaceC20923716nY
    public boolean LLJJJJLIIL() {
        return this.k;
    }

    public final IRoom LLLIIL() {
        return this.b;
    }

    @Override // X.InterfaceC20923716nY
    public boolean hasLogin() {
        return this.p;
    }

    @Override // X.InterfaceC20923716nY
    public boolean isEngineOn() {
        return this.l;
    }

    /* JADX WARN: Multi-variable type inference failed */
    public static void LLLILZLLLI(int i, long j, C20991216yR c20991216yR, Object[] objArr) {
        String str;
        Integer num;
        Integer num2;
        String str2;
        String str3;
        int iIntValue;
        int iIntValue2;
        String str4;
        String str5;
        String string;
        int iIntValue3;
        int iIntValue4;
        int iIntValue5;
        int iIntValue6;
        C20991316yS c20991316yS;
        MutableLiveData mutableLiveDataCg;
        AbstractC20956016sl abstractC20956016sl;
        String str6;
        C20991316yS c20991316yS2;
        InterfaceC20991516yU.LLLILZJ.getClass();
        int iIntValue7 = 0;
        str = "";
        if (i == 6) {
            if (6 == j && (c20991316yS2 = c20991216yR.i) != null) {
                Object obj = objArr[0];
                String str7 = obj instanceof String ? (String) obj : null;
                HashMap map = new HashMap();
                map.put("source", "rtc_connection_lost");
                map.put("error_code", String.valueOf(j));
                HashMap map2 = new HashMap();
                map2.put("business_api_name", "abnormal_finish");
                map2.put("android_event_key", "abnormal_finish");
                c20991316yS2.LJI.LJJ(c20991316yS2.LIZLLL(), "ttlive_pk_business_api_call", map, (int) j, str7 != null ? str7 : "", map2);
            }
            Iterator<InterfaceC20991816yX> it = c20991216yR.f.iterator();
            Intrinsics.checkNotNullExpressionValue(it, "iterator(...)");
            while (it.hasNext()) {
                InterfaceC20991816yX next = it.next();
                if (next != null) {
                    boolean z = objArr[0] instanceof String;
                    next.LLZIL();
                }
            }
            return;
        }
        if (i == 404) {
            c20991216yR.f4345m = true;
            C20991616yV c20991616yV = C20991616yV.LIZ;
            c20991616yV.getClass();
            if (!((Boolean) C20991616yV.LJFF.getValue(c20991616yV, C20991616yV.LIZIZ[3])).booleanValue() || (str6 = c20991216yR.y) == null || str6.length() <= 0) {
                return;
            }
            c20991216yR.LJIJJLI(str6, "mix_success");
            return;
        }
        if (i == 1) {
            Iterator<InterfaceC20991816yX> it2 = c20991216yR.f.iterator();
            Intrinsics.checkNotNullExpressionValue(it2, "iterator(...)");
            while (it2.hasNext()) {
                InterfaceC20991816yX next2 = it2.next();
                if (next2 != null) {
                    next2.LJIILLIIL(j);
                }
            }
            return;
        }
        if (i == 2) {
            Iterator<InterfaceC20991816yX> it3 = c20991216yR.f.iterator();
            Intrinsics.checkNotNullExpressionValue(it3, "iterator(...)");
            while (it3.hasNext()) {
                InterfaceC20991816yX next3 = it3.next();
                if (next3 != null) {
                    Intrinsics.checkNotNull(objArr[0], "null cannot be cast to non-null type kotlin.Int");
                    next3.onPushStreamQuality(j, ((Integer) r2).intValue());
                }
            }
            return;
        }
        if (i == 4) {
            C20991316yS c20991316yS3 = c20991216yR.i;
            long j2 = c20991216yR.q;
            c20991316yS3.getClass();
            c20991316yS3.LIZJ = System.currentTimeMillis();
            InterfaceC20920216mz interfaceC20920216mzLIZ = C20936616pd.LIZ();
            int i2 = (interfaceC20920216mzLIZ == null || (mutableLiveDataCg = interfaceC20920216mzLIZ.Cg()) == null || (abstractC20956016sl = (AbstractC20956016sl) mutableLiveDataCg.getValue()) == null) ? c20991316yS3.LJII : abstractC20956016sl.LIZIZ;
            HashMap<String, Object> mapLIZJ = c20991316yS3.LIZJ();
            mapLIZJ.put("duration", Long.valueOf(c20991316yS3.LIZJ - j2));
            mapLIZJ.put("curScene", Integer.valueOf(i2));
            mapLIZJ.put(Scene.SCENE_SERVICE, Integer.valueOf(c20991316yS3.LJII));
            c20991316yS3.LJI.LJIJJLI(c20991316yS3.LIZLLL(), "did_join_channel", "", mapLIZJ, 0, "");
            String str8 = c20991316yS3.LIZIZ;
            StringBuilder sb = StringBuilderCache.get();
            sb.append("onRtcStartSuccess cost ");
            sb.append(System.currentTimeMillis() - j2);
            sb.append("ms, curScene = ");
            sb.append(i2);
            ALogger.w(str8, StringBuilderCache.release(sb));
            Disposable disposable = c20991216yR.g;
            if (disposable != null) {
                disposable.dispose();
            }
            Iterator<InterfaceC20991816yX> it4 = c20991216yR.f.iterator();
            Intrinsics.checkNotNullExpressionValue(it4, "iterator(...)");
            while (it4.hasNext()) {
                InterfaceC20991816yX next4 = it4.next();
                if (next4 != null) {
                    next4.LJFF();
                }
            }
            return;
        }
        if (i == 7) {
            Object obj2 = objArr[0];
            if (obj2 != null) {
                C20991316yS c20991316yS4 = c20991216yR.i;
                if (c20991316yS4 != null) {
                    String linkId = obj2.toString();
                    Intrinsics.checkNotNullParameter(linkId, "linkId");
                    c20991316yS4.LJI.LJIJJLI(c20991316yS4.LIZLLL(), "did_user_join", linkId, c20991316yS4.LIZJ(), 0, "");
                    String str9 = c20991316yS4.LIZIZ;
                    StringBuilder sb2 = StringBuilderCache.get();
                    sb2.append("onUserJoin ");
                    sb2.append(linkId);
                    ALogger.w(str9, StringBuilderCache.release(sb2));
                }
                c20991216yR.u.LIZ(obj2.toString());
            }
            Iterator<InterfaceC20991816yX> it5 = c20991216yR.f.iterator();
            Intrinsics.checkNotNullExpressionValue(it5, "iterator(...)");
            while (it5.hasNext()) {
                InterfaceC20991816yX next5 = it5.next();
                if (next5 != null) {
                    Object obj3 = objArr[0];
                    Intrinsics.checkNotNull(obj3, "null cannot be cast to non-null type kotlin.String");
                    next5.onUserJoined((String) obj3);
                }
            }
            return;
        }
        if (i == 8) {
            Object obj4 = objArr[0];
            if (obj4 != null && (c20991316yS = c20991216yR.i) != null) {
                String linkId2 = obj4.toString();
                Intrinsics.checkNotNullParameter(linkId2, "linkId");
                c20991316yS.LJI.LJIJJLI(c20991316yS.LIZLLL(), "did_offline_of_uid", linkId2, c20991316yS.LIZJ(), 0, "");
                String str10 = c20991316yS.LIZIZ;
                StringBuilder sb3 = StringBuilderCache.get();
                sb3.append("onUserLeave ");
                sb3.append(linkId2);
                ALogger.w(str10, StringBuilderCache.release(sb3));
            }
            HashSet<String> hashSet = c20991216yR.f4346t;
            Object obj5 = objArr[0];
            Intrinsics.checkNotNull(obj5, "null cannot be cast to non-null type kotlin.String");
            hashSet.remove(obj5);
            C20991416yT c20991416yT = c20991216yR.u;
            Object obj6 = objArr[0];
            Intrinsics.checkNotNull(obj6, "null cannot be cast to non-null type kotlin.String");
            c20991416yT.LJII((String) obj6);
            Iterator<InterfaceC20991816yX> it6 = c20991216yR.f.iterator();
            Intrinsics.checkNotNullExpressionValue(it6, "iterator(...)");
            while (it6.hasNext()) {
                InterfaceC20991816yX next6 = it6.next();
                if (next6 != null) {
                    Object obj7 = objArr[0];
                    Intrinsics.checkNotNull(obj7, "null cannot be cast to non-null type kotlin.String");
                    next6.LJJIL((String) obj7, j);
                }
            }
            C20991616yV c20991616yV2 = C20991616yV.LIZ;
            c20991616yV2.getClass();
            if (((Boolean) C20991616yV.LJIIIZ.getValue(c20991616yV2, C20991616yV.LIZIZ[7])).booleanValue()) {
                Object obj8 = objArr[0];
                Intrinsics.checkNotNull(obj8, "null cannot be cast to non-null type kotlin.String");
                c20991216yR.LJIIIZ((String) obj8, false, "user_leave");
                Object obj9 = objArr[0];
                Intrinsics.checkNotNull(obj9, "null cannot be cast to non-null type kotlin.String");
                c20991216yR.LLJJJ((String) obj9, true, "user_leave");
                return;
            }
            return;
        }
        if (i == 11) {
            if (objArr.length > 4) {
                Object obj10 = objArr[3];
                Intrinsics.checkNotNull(obj10, "null cannot be cast to non-null type kotlin.Int");
                iIntValue5 = ((Integer) obj10).intValue();
                Object obj11 = objArr[4];
                Intrinsics.checkNotNull(obj11, "null cannot be cast to non-null type kotlin.Int");
                iIntValue6 = ((Integer) obj11).intValue();
            } else {
                iIntValue5 = 0;
                iIntValue6 = 0;
            }
            Object obj12 = objArr[0];
            if (obj12 != null) {
                C20991316yS c20991316yS5 = c20991216yR.i;
                if (c20991316yS5 != null) {
                    String linkId3 = obj12.toString();
                    Intrinsics.checkNotNullParameter(linkId3, "linkId");
                    c20991316yS5.LJ = System.currentTimeMillis();
                    c20991316yS5.LJI.LJIJJLI(c20991316yS5.LIZLLL(), "first_remote_video_decoded_of_uid", linkId3, c20991316yS5.LIZJ(), 0, "");
                    String str11 = c20991316yS5.LIZIZ;
                    StringBuilder sb4 = StringBuilderCache.get();
                    sb4.append("onFirstVideoFrame ");
                    sb4.append(linkId3);
                    ALogger.w(str11, StringBuilderCache.release(sb4));
                }
                C20991416yT c20991416yT2 = c20991216yR.u;
                String interactId = obj12.toString();
                Object obj13 = objArr[1];
                Pair<Integer, Integer> pair = new Pair<>(Integer.valueOf(iIntValue5), Integer.valueOf(iIntValue6));
                c20991416yT2.getClass();
                Intrinsics.checkNotNullParameter(interactId, "interactId");
                if (c20991416yT2.LJIIIIZZ(interactId) == null) {
                    c20991416yT2.LIZ(interactId);
                }
                C20991716yW c20991716yWLJIIIIZZ = c20991416yT2.LJIIIIZZ(interactId);
                if (c20991716yWLJIIIIZZ != null) {
                    c20991716yWLJIIIIZZ.LIZIZ = obj13;
                    c20991716yWLJIIIIZZ.LJII = pair;
                }
            }
            Iterator<InterfaceC20991816yX> it7 = c20991216yR.f.iterator();
            Intrinsics.checkNotNullExpressionValue(it7, "iterator(...)");
            while (it7.hasNext()) {
                InterfaceC20991816yX next7 = it7.next();
                if (next7 != null) {
                    Object obj14 = objArr[0];
                    next7.LLZILL(obj14 instanceof String ? (String) obj14 : null);
                }
            }
            Object obj15 = objArr[1];
            if (obj15 instanceof SurfaceView) {
                Iterator<InterfaceC20991816yX> it8 = c20991216yR.f.iterator();
                Intrinsics.checkNotNullExpressionValue(it8, "iterator(...)");
                while (it8.hasNext()) {
                    InterfaceC20991816yX next8 = it8.next();
                    if (next8 != null) {
                        Object obj16 = objArr[0];
                        String str12 = obj16 instanceof String ? (String) obj16 : null;
                        Object obj17 = objArr[1];
                        next8.LJIJJ(str12, obj17 instanceof SurfaceView ? (SurfaceView) obj17 : null, iIntValue5, iIntValue6);
                    }
                }
            } else if (obj15 instanceof TextureView) {
                Iterator<InterfaceC20991816yX> it9 = c20991216yR.f.iterator();
                Intrinsics.checkNotNullExpressionValue(it9, "iterator(...)");
                while (it9.hasNext()) {
                    InterfaceC20991816yX next9 = it9.next();
                    if (next9 != null) {
                        Object obj18 = objArr[0];
                        String str13 = obj18 instanceof String ? (String) obj18 : null;
                        Object obj19 = objArr[1];
                        next9.LJIJI(str13, obj19 instanceof TextureView ? (TextureView) obj19 : null, iIntValue5, iIntValue6);
                    }
                }
            } else if (obj15 instanceof InterfaceC637280OsN) {
                Iterator<InterfaceC20991816yX> it10 = c20991216yR.f.iterator();
                Intrinsics.checkNotNullExpressionValue(it10, "iterator(...)");
                while (it10.hasNext()) {
                    InterfaceC20991816yX next10 = it10.next();
                    if (next10 != null) {
                        Object obj20 = objArr[0];
                        String str14 = obj20 instanceof String ? (String) obj20 : null;
                        Object obj21 = objArr[1];
                        next10.LLLZLL(str14, obj21 != null ? new C20993716yq(obj21) : null, iIntValue5, iIntValue6);
                    }
                }
            }
            c20991216yR.i.LIZ(objArr[0], objArr[1]);
            return;
        }
        if (i == 14) {
            if (objArr.length > 4) {
                Object obj22 = objArr[3];
                Intrinsics.checkNotNull(obj22, "null cannot be cast to non-null type kotlin.Int");
                iIntValue3 = ((Integer) obj22).intValue();
                Object obj23 = objArr[4];
                Intrinsics.checkNotNull(obj23, "null cannot be cast to non-null type kotlin.Int");
                iIntValue4 = ((Integer) obj23).intValue();
            } else {
                iIntValue3 = 0;
                iIntValue4 = 0;
            }
            C20991416yT c20991416yT3 = c20991216yR.u;
            String interactId2 = String.valueOf(objArr[0]);
            Object obj24 = objArr[1];
            Pair<Integer, Integer> pair2 = new Pair<>(Integer.valueOf(iIntValue3), Integer.valueOf(iIntValue4));
            c20991416yT3.getClass();
            Intrinsics.checkNotNullParameter(interactId2, "interactId");
            if (c20991416yT3.LJIIIIZZ(interactId2) == null) {
                c20991416yT3.LIZ(interactId2);
            }
            C20991716yW c20991716yWLJIIIIZZ2 = c20991416yT3.LJIIIIZZ(interactId2);
            if (c20991716yWLJIIIIZZ2 != null) {
                c20991716yWLJIIIIZZ2.LIZJ = true;
                if (!Intrinsics.areEqual(c20991716yWLJIIIIZZ2.LIZIZ, obj24)) {
                    c20991716yWLJIIIIZZ2.LIZIZ = obj24;
                    c20991716yWLJIIIIZZ2.LJII = pair2;
                }
            }
            Object obj25 = objArr[0];
            if (obj25 != null) {
                C20991316yS c20991316yS6 = c20991216yR.i;
                String linkId4 = obj25.toString();
                List<C20991716yW> listLJIIIZ = c20991216yR.u.LJIIIZ();
                ArrayList arrayList = new ArrayList();
                for (Object obj26 : listLJIIIZ) {
                    if (StringsKt__StringsJVMKt.startsWith$default(((C20991716yW) obj26).LIZ, "1_", false, 2, null)) {
                        arrayList.add(obj26);
                    }
                }
                int size = arrayList.size();
                c20991316yS6.getClass();
                Intrinsics.checkNotNullParameter(linkId4, "linkId");
                c20991316yS6.LJFF = System.currentTimeMillis();
                HashMap<String, Object> mapLIZJ2 = c20991316yS6.LIZJ();
                mapLIZJ2.put("frame_index", Integer.valueOf(size));
                c20991316yS6.LJI.LJIJJLI(c20991316yS6.LIZLLL(), "first_remote_video_frame_render", linkId4, mapLIZJ2, 0, "");
                String str15 = c20991316yS6.LIZIZ;
                StringBuilder sb5 = StringBuilderCache.get();
                sb5.append("onFirstVideoFrameRender ");
                sb5.append(linkId4);
                ALogger.i(str15, StringBuilderCache.release(sb5));
                c20991216yR.q = 0L;
            }
            Iterator<InterfaceC20991816yX> it11 = c20991216yR.f.iterator();
            Intrinsics.checkNotNullExpressionValue(it11, "iterator(...)");
            while (it11.hasNext()) {
                InterfaceC20991816yX next11 = it11.next();
                if (next11 != null) {
                    Object obj27 = objArr[0];
                    next11.LLLZL(iIntValue3, iIntValue4, obj27 instanceof String ? (String) obj27 : null, objArr[1]);
                }
            }
            Object obj28 = objArr[1];
            if (obj28 instanceof SurfaceView) {
                Iterator<InterfaceC20991816yX> it12 = c20991216yR.f.iterator();
                Intrinsics.checkNotNullExpressionValue(it12, "iterator(...)");
                while (it12.hasNext()) {
                    InterfaceC20991816yX next12 = it12.next();
                    if (next12 != null) {
                        Object obj29 = objArr[0];
                        String str16 = obj29 instanceof String ? (String) obj29 : null;
                        Object obj30 = objArr[1];
                        next12.LJJIIZ(str16, obj30 instanceof SurfaceView ? (SurfaceView) obj30 : null, iIntValue3, iIntValue4);
                    }
                }
                return;
            }
            if (obj28 instanceof TextureView) {
                Iterator<InterfaceC20991816yX> it13 = c20991216yR.f.iterator();
                Intrinsics.checkNotNullExpressionValue(it13, "iterator(...)");
                while (it13.hasNext()) {
                    InterfaceC20991816yX next13 = it13.next();
                    if (next13 != null) {
                        Object obj31 = objArr[0];
                        String str17 = obj31 instanceof String ? (String) obj31 : null;
                        Object obj32 = objArr[1];
                        next13.LJJIFFI(str17, obj32 instanceof TextureView ? (TextureView) obj32 : null, iIntValue3, iIntValue4);
                    }
                }
                return;
            }
            if (obj28 instanceof InterfaceC637280OsN) {
                Iterator<InterfaceC20991816yX> it14 = c20991216yR.f.iterator();
                Intrinsics.checkNotNullExpressionValue(it14, "iterator(...)");
                while (it14.hasNext()) {
                    InterfaceC20991816yX next14 = it14.next();
                    if (next14 != null) {
                        Object obj33 = objArr[0];
                        String str18 = obj33 instanceof String ? (String) obj33 : null;
                        Object obj34 = objArr[1];
                        next14.LLLZZIL(str18, obj34 != null ? new C20993716yq(obj34) : null, iIntValue3, iIntValue4);
                    }
                }
                return;
            }
            return;
        }
        if (i == 10) {
            Object obj35 = objArr[0];
            if (obj35 == null || (string = obj35.toString()) == null) {
                return;
            }
            C20991316yS c20991316yS7 = c20991216yR.i;
            if (c20991316yS7 != null) {
                c20991316yS7.LJIIIIZZ(string);
            }
            Iterator<InterfaceC20991816yX> it15 = c20991216yR.f.iterator();
            Intrinsics.checkNotNullExpressionValue(it15, "iterator(...)");
            while (it15.hasNext()) {
                InterfaceC20991816yX next15 = it15.next();
                if (next15 != null) {
                    next15.onFirstRemoteAudioFrame(string);
                }
            }
            return;
        }
        if (i == 9) {
            Iterator<InterfaceC20991816yX> it16 = c20991216yR.f.iterator();
            Intrinsics.checkNotNullExpressionValue(it16, "iterator(...)");
            while (it16.hasNext()) {
                InterfaceC20991816yX next16 = it16.next();
                if (next16 != null) {
                    Object obj36 = objArr[0];
                    String[] strArr = obj36 instanceof String[] ? (String[]) obj36 : null;
                    Object obj37 = objArr[1];
                    boolean[] zArr = obj37 instanceof boolean[] ? (boolean[]) obj37 : null;
                    Object obj38 = objArr[2];
                    next16.LJIIJJI(strArr, zArr, obj38 instanceof int[] ? (int[]) obj38 : null);
                }
            }
            return;
        }
        if (i == 15) {
            Object obj39 = objArr[0];
            if (!(obj39 instanceof String) || (str5 = (String) obj39) == null) {
                return;
            }
            C20991316yS c20991316yS8 = c20991216yR.i;
            if (c20991316yS8 != null) {
                Object obj40 = objArr[1];
                if (!(obj40 instanceof Boolean)) {
                    obj40 = null;
                }
                c20991316yS8.LJIILJJIL(str5, Intrinsics.areEqual(obj40, Boolean.TRUE));
            }
            C20991416yT c20991416yT4 = c20991216yR.u;
            Object obj41 = objArr[1];
            if (!(obj41 instanceof Boolean)) {
                obj41 = null;
            }
            c20991416yT4.LJFF(str5, Intrinsics.areEqual(obj41, Boolean.TRUE));
            Iterator<InterfaceC20991816yX> it17 = c20991216yR.f.iterator();
            Intrinsics.checkNotNullExpressionValue(it17, "iterator(...)");
            while (it17.hasNext()) {
                InterfaceC20991816yX next17 = it17.next();
                if (next17 != null) {
                    Object obj42 = objArr[1];
                    next17.LJIIIIZZ(str5, obj42 instanceof Boolean ? (Boolean) obj42 : null);
                }
            }
            return;
        }
        if (i == 16) {
            Object obj43 = objArr[0];
            if (!(obj43 instanceof String) || (str4 = (String) obj43) == null) {
                return;
            }
            C20991316yS c20991316yS9 = c20991216yR.i;
            if (c20991316yS9 != null) {
                Object obj44 = objArr[1];
                if (!(obj44 instanceof Boolean)) {
                    obj44 = null;
                }
                c20991316yS9.LJIILIIL(str4, Intrinsics.areEqual(obj44, Boolean.TRUE));
            }
            C20991416yT c20991416yT5 = c20991216yR.u;
            Object obj45 = objArr[1];
            if (!(obj45 instanceof Boolean)) {
                obj45 = null;
            }
            c20991416yT5.LJ(str4, Intrinsics.areEqual(obj45, Boolean.TRUE));
            Iterator<InterfaceC20991816yX> it18 = c20991216yR.f.iterator();
            Intrinsics.checkNotNullExpressionValue(it18, "iterator(...)");
            while (it18.hasNext()) {
                InterfaceC20991816yX next18 = it18.next();
                if (next18 != null) {
                    Object obj46 = objArr[1];
                    next18.LJJ(str4, obj46 instanceof Boolean ? (Boolean) obj46 : null);
                }
            }
            return;
        }
        if (i == 301) {
            HashMap map3 = new HashMap();
            map3.put("error_core", String.valueOf(objArr[0]));
            map3.put("target_room_id", String.valueOf(objArr[1]));
            C20991316yS c20991316yS10 = c20991216yR.i;
            if (c20991316yS10 != null) {
                Object obj47 = objArr[0];
                Intrinsics.checkNotNull(obj47, "null cannot be cast to non-null type com.bytedance.android.livesdk.revenue.service.livecore.IForwardStreamError");
                c20991316yS10.LJIIJ(((InterfaceC643660P6j) obj47).value(), String.valueOf(objArr[1]));
                return;
            }
            return;
        }
        if (i == 302) {
            HashMap map4 = new HashMap();
            map4.put("error_core", String.valueOf(objArr[0]));
            map4.put("target_room_id", String.valueOf(objArr[1]));
            C20991316yS c20991316yS11 = c20991216yR.i;
            if (c20991316yS11 != null) {
                Object obj48 = objArr[0];
                Intrinsics.checkNotNull(obj48, "null cannot be cast to non-null type com.bytedance.android.livesdk.revenue.service.livecore.IForwardStreamError");
                c20991316yS11.LJIIJJI(((InterfaceC643660P6j) obj48).value(), String.valueOf(objArr[1]));
                return;
            }
            return;
        }
        if (i == 303) {
            HashMap map5 = new HashMap();
            map5.put("error_code", String.valueOf(objArr[0]));
            map5.put("target_room_id", String.valueOf(objArr[1]));
            C20991316yS c20991316yS12 = c20991216yR.i;
            if (c20991316yS12 != null) {
                Object obj49 = objArr[0];
                Intrinsics.checkNotNull(obj49, "null cannot be cast to non-null type com.bytedance.android.livesdk.revenue.service.livecore.IForwardStreamError");
                c20991316yS12.LJIIIZ(((InterfaceC643660P6j) obj49).value(), String.valueOf(objArr[1]));
                return;
            }
            return;
        }
        if (i == 401) {
            HashMap map6 = new HashMap();
            map6.put("result", j == 0 ? "success" : "failed");
            map6.put("result_core", String.valueOf(j));
            C20991316yS c20991316yS13 = c20991216yR.i;
            if (c20991316yS13 != null) {
                c20991316yS13.LJI((int) j);
                return;
            }
            return;
        }
        if (i == 21) {
            Iterator<InterfaceC20991816yX> it19 = c20991216yR.f.iterator();
            Intrinsics.checkNotNullExpressionValue(it19, "iterator(...)");
            while (it19.hasNext()) {
                InterfaceC20991816yX next19 = it19.next();
                if (next19 != null) {
                    Object obj50 = objArr[0];
                    String str19 = obj50 instanceof String ? (String) obj50 : null;
                    Object obj51 = objArr[1];
                    next19.onUserBinaryMessageReceived(str19, obj51 instanceof ByteBuffer ? (ByteBuffer) obj51 : null);
                }
            }
            return;
        }
        if (i == 19) {
            if (objArr.length > 2) {
                Object obj52 = objArr[1];
                Intrinsics.checkNotNull(obj52, "null cannot be cast to non-null type kotlin.Int");
                iIntValue = ((Integer) obj52).intValue();
                Object obj53 = objArr[2];
                Intrinsics.checkNotNull(obj53, "null cannot be cast to non-null type kotlin.Int");
                iIntValue2 = ((Integer) obj53).intValue();
            } else {
                iIntValue = 0;
                iIntValue2 = 0;
            }
            Object obj54 = objArr[0];
            if (obj54 != null) {
                c20991216yR.u.LJI(obj54.toString(), new Pair<>(Integer.valueOf(iIntValue), Integer.valueOf(iIntValue2)));
                Iterator<InterfaceC20991816yX> it20 = c20991216yR.f.iterator();
                Intrinsics.checkNotNullExpressionValue(it20, "iterator(...)");
                while (it20.hasNext()) {
                    InterfaceC20991816yX next20 = it20.next();
                    if (next20 != null) {
                        next20.LJJIZ(obj54.toString(), iIntValue, iIntValue2);
                    }
                }
                return;
            }
            return;
        }
        if (i == 506) {
            StringBuilder sb6 = StringBuilderCache.get();
            sb6.append("Login Result: ");
            sb6.append(j);
            ALogger.e("AnchorRtcManager", StringBuilderCache.release(sb6));
            C20991316yS c20991316yS14 = c20991216yR.i;
            if (c20991316yS14 != null) {
                c20991316yS14.LJIIL(j);
                return;
            }
            return;
        }
        if (i == 507) {
            Object obj55 = objArr[0];
            if (!(obj55 instanceof String) || (str2 = (String) obj55) == null) {
                str2 = "";
            }
            Object obj56 = objArr[1];
            if ((obj56 instanceof String) && (str3 = (String) obj56) != null) {
                str = str3;
            }
            Iterator<InterfaceC20991816yX> it21 = c20991216yR.f.iterator();
            Intrinsics.checkNotNullExpressionValue(it21, "iterator(...)");
            while (it21.hasNext()) {
                InterfaceC20991816yX next21 = it21.next();
                if (next21 != null) {
                    next21.LLIIIILZ(str2, str);
                }
            }
            StringBuilder sb7 = StringBuilderCache.get();
            sb7.append("onUserMessageReceivedOutsideRoom fromUid:");
            sb7.append(str2);
            sb7.append(", message:");
            sb7.append(str);
            C21223317um.LIZJ(4, "AnchorRtcManager", StringBuilderCache.release(sb7), null);
            return;
        }
        if (i == 27) {
            Object obj57 = objArr[0];
            int iIntValue8 = (!(obj57 instanceof Integer) || (num2 = (Integer) obj57) == null) ? 0 : num2.intValue();
            Object obj58 = objArr[1];
            if ((obj58 instanceof Integer) && (num = (Integer) obj58) != null) {
                iIntValue7 = num.intValue();
            }
            Iterator<InterfaceC20991816yX> it22 = c20991216yR.f.iterator();
            Intrinsics.checkNotNullExpressionValue(it22, "iterator(...)");
            while (it22.hasNext()) {
                InterfaceC20991816yX next22 = it22.next();
                if (next22 != null) {
                    next22.LLI(iIntValue8, iIntValue7);
                }
            }
            StringBuilder sb8 = StringBuilderCache.get();
            sb8.append("createAndInvisibleJoinRtcRoom result businessType: ");
            sb8.append(iIntValue8);
            sb8.append(", state: ");
            sb8.append(iIntValue7);
            C21223317um.LIZJ(4, "AnchorRtcManager", StringBuilderCache.release(sb8), null);
        }
    }

    @Override // X.InterfaceC20923716nY
    public void LIZLLL() {
        InterfaceC20991516yU interfaceC20991516yU = this.c;
        if (interfaceC20991516yU != null) {
            interfaceC20991516yU.LIZLLL();
        }
    }

    @Override // X.InterfaceC20923716nY
    public InterfaceC20972916vU LJJII() {
        return new C20989716yC();
    }

    @Override // X.InterfaceC20923716nY
    public void LJJLIIIJLJLI() {
        InterfaceC20991516yU interfaceC20991516yU = this.c;
        if (interfaceC20991516yU != null) {
            interfaceC20991516yU.LJJLIIIJLJLI();
        }
    }

    @Override // X.InterfaceC20923716nY
    public void LJJLIIIJLLLLLLLZ() {
        InterfaceC20991516yU interfaceC20991516yU = this.c;
        if (interfaceC20991516yU != null) {
            interfaceC20991516yU.LJJLIIIJLLLLLLLZ();
        }
    }

    public void LJLL() {
        InterfaceC20991516yU interfaceC20991516yU = this.c;
        if (interfaceC20991516yU != null) {
            interfaceC20991516yU.LJLL();
        }
    }

    @Override // X.InterfaceC20923716nY
    public String getLiveCoreExtInfo() {
        String str = this.y;
        if (str == null) {
            return "";
        }
        return str;
    }

    @Override // X.InterfaceC20923716nY
    public String getRtcExtInfo() {
        String str = this.x;
        if (str == null) {
            return "";
        }
        return str;
    }

    @Override // X.InterfaceC20923716nY
    public void LJJJJJL() {
        InterfaceC20991516yU interfaceC20991516yU = this.c;
        if (interfaceC20991516yU != null) {
            interfaceC20991516yU.LJLLILLLL();
        }
        InterfaceC20991516yU interfaceC20991516yU2 = this.c;
        if (interfaceC20991516yU2 != null) {
            interfaceC20991516yU2.LIZLLL();
        }
    }

    @Override // X.InterfaceC20923716nY
    public boolean LJJLL() {
        InterfaceC20944716qw interfaceC20944716qw = this.s;
        if (interfaceC20944716qw == null || !interfaceC20944716qw.LJJLL()) {
            return false;
        }
        return true;
    }

    @Override // X.InterfaceC20923716nY
    public String LLIFFJFJJ() {
        String rtcRoomId;
        InterfaceC20991516yU interfaceC20991516yU = this.c;
        if (interfaceC20991516yU == null || (rtcRoomId = interfaceC20991516yU.getRtcRoomId()) == null) {
            return "";
        }
        return rtcRoomId;
    }

    public C20993716yq LLLIIII() {
        InterfaceC20993116yk interfaceC20993116yk = this.d;
        if (interfaceC20993116yk != null) {
            return new C20993716yq(interfaceC20993116yk);
        }
        return null;
    }

    public Boolean LLLILZ() {
        InterfaceC20991516yU interfaceC20991516yU = this.c;
        if (interfaceC20991516yU != null) {
            return Boolean.valueOf(interfaceC20991516yU.LJJZZI());
        }
        return null;
    }

    public final IConfig getConfig() {
        InterfaceC20991516yU interfaceC20991516yU = this.c;
        if (interfaceC20991516yU != null) {
            return interfaceC20991516yU.getConfig();
        }
        return null;
    }

    @Override // X.InterfaceC20923716nY
    public C316830CNi LJ() {
        return C20992116ya.LIZ(new C20991916yY(this.c, this.l, C20878516gG.LIZIZ(this.u.LIZLLL()), LLLII(), this.n));
    }

    @Override // X.InterfaceC20923716nY
    public boolean LJIILIIL() {
        IConfig config;
        InterfaceC20991516yU interfaceC20991516yU = this.c;
        if (interfaceC20991516yU == null || (config = interfaceC20991516yU.getConfig()) == null || !config.LJIILIIL()) {
            return false;
        }
        return true;
    }

    @Override // X.InterfaceC20923716nY
    public C20991416yT LJJIFFI() {
        C20991416yT c20991416yT = this.u;
        c20991416yT.getClass();
        C20991416yT c20991416yT2 = new C20991416yT();
        c20991416yT2.LIZ.addAll(c20991416yT.LIZ);
        return c20991416yT2;
    }

    @Override // X.InterfaceC20923716nY
    public C20993716yq LJJIIZI() {
        InterfaceC20944716qw interfaceC20944716qw = this.s;
        C0P7B c0p7bP5 = null;
        if (interfaceC20944716qw == null || interfaceC20944716qw.P5() == null) {
            return null;
        }
        InterfaceC20944716qw interfaceC20944716qw2 = this.s;
        if (interfaceC20944716qw2 != null) {
            c0p7bP5 = interfaceC20944716qw2.P5();
        }
        Intrinsics.checkNotNull(c0p7bP5);
        return new C20993716yq(c0p7bP5);
    }

    /* JADX WARN: Removed duplicated region for block: B:14:0x001e A[PHI: r0
      0x001e: PHI (r0v3 java.lang.String) = (r0v2 java.lang.String), (r0v4 java.lang.String) binds: [B:12:0x001b, B:5:0x0008] A[DONT_GENERATE, DONT_INLINE], RETURN] */
    @Override // X.InterfaceC20923716nY
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct add '--show-bad-code' argument
    */
    public java.lang.String LLJJIJI() {
        /*
            r3 = this;
            X.16yU r0 = r3.c
            java.lang.String r2 = ""
            if (r0 != 0) goto Lb
            java.lang.String r0 = r3.A
            if (r0 != 0) goto L1e
        La:
            return r2
        Lb:
            com.bytedance.android.livesdk.revenue.service.livecore.IConfig r1 = r0.getConfig()
            boolean r0 = r1 instanceof X.InterfaceC20944716qw
            if (r0 == 0) goto La
            X.16qw r1 = (X.InterfaceC20944716qw) r1
            if (r1 == 0) goto La
            java.lang.String r0 = r1.getLinkerSessionId()
            if (r0 != 0) goto L1e
            return r2
        L1e:
            return r0
        */
        throw new UnsupportedOperationException("Method not decompiled: X.C20991216yR.LLJJIJI():java.lang.String");
    }

    @Override // X.InterfaceC20923716nY
    public String LLJJJJ() {
        C0P7W c0p7wLLI;
        C0P7V rtcExtInfo;
        String interactId;
        InterfaceC20991516yU interfaceC20991516yU = this.c;
        if (interfaceC20991516yU == null || (c0p7wLLI = interfaceC20991516yU.LLI()) == null || (rtcExtInfo = c0p7wLLI.getRtcExtInfo()) == null || (interactId = rtcExtInfo.getInteractId()) == null) {
            return "";
        }
        return interactId;
    }

    public C20993716yq LLLIIIIL() {
        InterfaceC20944716qw interfaceC20944716qw;
        C0P7C mixStreamType;
        InterfaceC20944716qw interfaceC20944716qw2 = this.s;
        if (interfaceC20944716qw2 == null || interfaceC20944716qw2.getMixStreamType() == null || (interfaceC20944716qw = this.s) == null || (mixStreamType = interfaceC20944716qw.getMixStreamType()) == null) {
            return null;
        }
        return new C20993716yq(mixStreamType);
    }

    @Override // X.InterfaceC20923716nY
    public C316830CNi createRtcData() {
        C20991916yY c20991916yY = new C20991916yY(this.c, this.l, C20878516gG.LIZIZ(this.u.LIZLLL()), LLLII(), false);
        this.l = false;
        return C20992116ya.LIZ(c20991916yY);
    }

    @Override // X.InterfaceC20923716nY
    public C20993716yq getLiveCore() {
        InterfaceC20989816yD liveCore;
        InterfaceC20993116yk interfaceC20993116yk = this.d;
        if ((interfaceC20993116yk == null || (liveCore = interfaceC20993116yk.getLiveCore()) == null) && (liveCore = this.e) == null) {
            return null;
        }
        return new C20993716yq(liveCore);
    }

    public String getRtcAppId() {
        C0P7W c0p7wLLI;
        String rtcAppId;
        InterfaceC20991516yU interfaceC20991516yU = this.c;
        if (interfaceC20991516yU == null || (c0p7wLLI = interfaceC20991516yU.LLI()) == null || (rtcAppId = c0p7wLLI.getRtcAppId()) == null) {
            return "";
        }
        return rtcAppId;
    }

    @Override // X.InterfaceC20923716nY
    public void logout() {
        InterfaceC20993416yn rtcEngine;
        this.p = false;
        InterfaceC20991516yU interfaceC20991516yU = this.c;
        if (interfaceC20991516yU != null && (rtcEngine = interfaceC20991516yU.getRtcEngine()) != null) {
            rtcEngine.logout();
        }
    }

    @Override // X.InterfaceC20923716nY
    public void onPause() {
        if (this.l) {
            StringBuilder sb = StringBuilderCache.get();
            sb.append("AnchorRtcManager");
            sb.append(" onPause");
            LLIIJI(false, StringBuilderCache.release(sb));
        }
    }

    @Override // X.InterfaceC20923716nY
    public void onResume() {
        if (this.l) {
            StringBuilder sb = StringBuilderCache.get();
            sb.append("AnchorRtcManager");
            sb.append(" onResume");
            LLIIJI(true, StringBuilderCache.release(sb));
        }
    }

    @Override // X.InterfaceC20923716nY
    public void LJFF() {
        InterfaceC20991516yU interfaceC20991516yU = this.c;
        if (interfaceC20991516yU != null) {
            interfaceC20991516yU.LJFF();
        }
        C20991316yS c20991316yS = this.i;
        if (c20991316yS != null) {
            ALogger.w(c20991316yS.LIZIZ, "startPushData");
            c20991316yS.LJI.LJIJ(c20991316yS.LIZLLL(), "push_data_in_advance", c20991316yS.LIZJ(), false);
        }
    }

    @Override // X.InterfaceC20923716nY
    public void LJIIL() {
        Integer num = this.w;
        if (num != null) {
            int iIntValue = num.intValue();
            Object obj = null;
            Object objLIZJ = ((InterfaceC20871816fB) C658270Pl8.LIZ(InterfaceC20871816fB.class)).getFactory().LIZJ(Reflection.getOrCreateKotlinClass(C0P7J.class), null);
            if (objLIZJ instanceof C0P7J) {
                obj = objLIZJ;
            }
            C0P7J c0p7j = (C0P7J) obj;
            if (c0p7j == null) {
                return;
            }
            c0p7j.setInt("audioBitrate", iIntValue);
            InterfaceC20989816yD interfaceC20989816yDLLLII = LLLII();
            if (interfaceC20989816yDLLLII != null) {
                interfaceC20989816yDLLLII.LJJIZ(c0p7j);
            }
            c0p7j.release();
        }
    }

    @Override // X.InterfaceC20923716nY
    public List<C20993716yq> LJJ() {
        ArrayList arrayList = new ArrayList();
        ArrayList<C0PA4> arrayList2 = this.v;
        ArrayList arrayList3 = new ArrayList(CollectionsKt__IterablesKt.collectionSizeOrDefault(arrayList2, 10));
        Iterator<C0PA4> it = arrayList2.iterator();
        while (it.hasNext()) {
            arrayList3.add(new C20993716yq(it.next()));
        }
        arrayList.addAll(arrayList3);
        return arrayList;
    }

    @Override // X.InterfaceC20923716nY
    public void LLILZ() {
        this.o = false;
        InterfaceC20991516yU interfaceC20991516yU = this.c;
        if (interfaceC20991516yU != null) {
            interfaceC20991516yU.LJJLIIIJJIZ();
        }
        C20991316yS c20991316yS = this.i;
        if (c20991316yS != null) {
            c20991316yS.LJI.LJIJ(c20991316yS.LIZLLL(), "stop_forward_stream", c20991316yS.LIZJ(), false);
        }
        ALogger.e("AnchorRtcManager", "stopForwardStream");
    }

    public final InterfaceC20989816yD LLLII() {
        C20993716yq liveCore = getLiveCore();
        Object obj = null;
        if (liveCore == null) {
            return null;
        }
        Object obj2 = liveCore.LIZ;
        if (obj2 instanceof InterfaceC406280Fpf) {
            if (obj2 instanceof InterfaceC20989816yD) {
                obj = obj2;
            }
            return (InterfaceC20989816yD) obj;
        }
        Object objLJ = ((InterfaceC20871816fB) C658270Pl8.LIZ(InterfaceC20871816fB.class)).getFactory().LJ(Reflection.getOrCreateKotlinClass(InterfaceC20989816yD.class), liveCore.LIZIZ);
        if (objLJ instanceof InterfaceC20989816yD) {
            obj = objLJ;
        }
        return (InterfaceC20989816yD) obj;
    }

    @Override // X.InterfaceC20923716nY
    public int getMixType() {
        C0P7C mixStreamType;
        InterfaceC20944716qw interfaceC20944716qw = this.s;
        if (interfaceC20944716qw != null) {
            mixStreamType = interfaceC20944716qw.getMixStreamType();
        } else {
            mixStreamType = null;
        }
        C643810P6y c643810P6y = C0P7C.LLLJ;
        c643810P6y.getClass();
        if (Intrinsics.areEqual(mixStreamType, C643810P6y.LIZIZ)) {
            return 1;
        }
        c643810P6y.getClass();
        if (Intrinsics.areEqual(mixStreamType, C643810P6y.LIZJ)) {
            return 2;
        }
        c643810P6y.getClass();
        if (Intrinsics.areEqual(mixStreamType, C643810P6y.LIZLLL)) {
            return 3;
        }
        return 0;
    }

    @Override // X.InterfaceC20923716nY
    public String LLILIL() {
        C0P7C mixStreamType;
        String str;
        InterfaceC20944716qw interfaceC20944716qw = this.s;
        String strCom_ss_android_ugc_aweme_lancet_MemoryOptLancet_toString = null;
        if (interfaceC20944716qw != null) {
            mixStreamType = interfaceC20944716qw.getMixStreamType();
        } else {
            mixStreamType = null;
        }
        C643810P6y c643810P6y = C0P7C.LLLJ;
        if (Intrinsics.areEqual(mixStreamType, C643810P6y.LIZIZ)) {
            str = "SERVER_MIX";
        } else if (Intrinsics.areEqual(mixStreamType, C643810P6y.LIZJ)) {
            str = "CLIENT_MIX";
        } else if (Intrinsics.areEqual(mixStreamType, C643810P6y.LIZLLL)) {
            str = "RTC_CLIENT_MIX";
        } else {
            str = "error";
        }
        try {
            JSONObject jSONObjectOptJSONObject = new JSONObject(this.x).optJSONObject("live_rtc_video_param");
            if (jSONObjectOptJSONObject != null) {
                strCom_ss_android_ugc_aweme_lancet_MemoryOptLancet_toString = GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_MemoryOptLancet_toString(jSONObjectOptJSONObject);
            }
            return O.C("合流方式：", str, " \n \nRTC推流参数：", strCom_ss_android_ugc_aweme_lancet_MemoryOptLancet_toString, " \n \nLiveCore推流参数：", this.y, '\n');
        } catch (Exception e) {
            CatcherTrace.reportThrowable(e, "c.b.a.l.rev4.rt.anc20", "grtdei", "java/lang/Exception", ProfileManager.VERSION);
            return "";
        }
    }

    public void LLLLII() {
        InterfaceC20993116yk interfaceC20993116yk;
        this.o = false;
        this.f4345m = false;
        InterfaceC20991516yU interfaceC20991516yU = this.c;
        if (interfaceC20991516yU != null) {
            interfaceC20991516yU.LJJLIIIJJIZ();
        }
        InterfaceC20991516yU interfaceC20991516yU2 = this.c;
        if (interfaceC20991516yU2 != null) {
            interfaceC20991516yU2.stop(false);
        }
        InterfaceC20991516yU interfaceC20991516yU3 = this.c;
        if (interfaceC20991516yU3 != null) {
            interfaceC20991516yU3.dispose();
        }
        if (((Boolean) C0QEJ.LJI.getValue(null, C0QEJ.LIZ[5])).booleanValue() && (interfaceC20993116yk = this.d) != null) {
            InterfaceC636780OrZ interfaceC636780OrZLLIIIZ = interfaceC20993116yk.LLIIIZ();
            if (interfaceC636780OrZLLIIIZ != null) {
                interfaceC636780OrZLLIIIZ.LJLJL();
            }
        } else {
            InterfaceC20989816yD interfaceC20989816yDLLLII = LLLII();
            if (interfaceC20989816yDLLLII != null) {
                interfaceC20989816yDLLLII.LJLJL();
            }
        }
        Disposable disposable = this.g;
        if (disposable != null) {
            disposable.dispose();
        }
        this.u.LIZIZ("onDestroy");
        HashSet<String> hashSet = this.f4346t;
        if (hashSet != null) {
            hashSet.clear();
        }
        InterfaceC20993816yr interfaceC20993816yr = (InterfaceC20993816yr) this.B.getValue();
        if (interfaceC20993816yr != null) {
            interfaceC20993816yr.release();
        }
        QmiHandler.removeCallbacksAndMessages2(this.h, null);
        C20988516y0 c20988516y0 = this.z;
        c20988516y0.getClass();
        c20988516y0.LIZ.clear();
    }

    @Override // X.InterfaceC20923716nY
    public void H5(boolean z) {
        InterfaceC20944716qw interfaceC20944716qw = this.s;
        if (interfaceC20944716qw != null) {
            interfaceC20944716qw.H5(z);
        }
    }

    @Override // X.InterfaceC20923716nY
    public void LJIILL(boolean z) {
        IConfig config;
        InterfaceC20991516yU interfaceC20991516yU = this.c;
        if (interfaceC20991516yU != null && (config = interfaceC20991516yU.getConfig()) != null) {
            config.LJIILL(z);
        }
    }

    @Override // X.InterfaceC20923716nY
    public void LJIJI(boolean z) {
        IConfig config = getConfig();
        if (config != null) {
            config.LJIJI(z);
        }
    }

    @Override // X.InterfaceC20923716nY
    public void LJJLIIIJL(String waterMarkId) {
        Intrinsics.checkNotNullParameter(waterMarkId, "waterMarkId");
        InterfaceC20991516yU interfaceC20991516yU = this.c;
        if (interfaceC20991516yU != null) {
            interfaceC20991516yU.LJJLIIIJL(waterMarkId);
        }
    }

    @Override // X.InterfaceC20923716nY
    public void LJLILLLLZI(InterfaceC20991816yX listener) {
        Intrinsics.checkNotNullParameter(listener, "listener");
        this.f.remove(listener);
    }

    @Override // X.InterfaceC20923716nY
    public void sendSdkControlMsg(String message) {
        Intrinsics.checkNotNullParameter(message, "message");
        InterfaceC20991516yU interfaceC20991516yU = this.c;
        if (interfaceC20991516yU != null) {
            interfaceC20991516yU.sendSdkControlMsg(message);
        }
    }

    @Override // X.InterfaceC20923716nY
    public void LLIZ(InterfaceC20991816yX listener) {
        Intrinsics.checkNotNullParameter(listener, "listener");
        if (this.f.contains(listener)) {
            return;
        }
        this.f.add(listener);
    }

    public void LLLLIIIILLL(LiveTracingMonitorKt.EventModule eventModule) {
        Intrinsics.checkNotNullParameter(eventModule, "eventModule");
        C20991316yS c20991316yS = this.i;
        c20991316yS.getClass();
        C20949616rj c20949616rj = c20991316yS.LJI;
        c20949616rj.getClass();
        c20949616rj.LIZJ.remove(eventModule);
    }

    public static InterfaceC20993816yr LLLJIL(C20991216yR c20991216yR) {
        C669290Q6y c669290Q6y = C669290Q6y.LIZ;
        c669290Q6y.getClass();
        if (((Boolean) C669290Q6y.LIZJ.getValue(c669290Q6y, C669290Q6y.LIZIZ[0])).booleanValue()) {
            ALogger.i("ttlive_interact", "enable rtc client metadata sign");
            return ((InterfaceC20993516yo) C658270Pl8.LIZ(InterfaceC20993516yo.class)).createStreamSignHelper(c20991216yR.b);
        }
        return null;
    }

    @Override // X.InterfaceC20923716nY
    public void LIZJ(boolean z) {
        InterfaceC645110PBy interfaceC645110PBy;
        InterfaceC645110PBy interfaceC645110PBy2;
        this.k = z;
        InterfaceC20991516yU interfaceC20991516yU = this.c;
        if (interfaceC20991516yU != null && InterfaceC645110PBy.class.isAssignableFrom(interfaceC20991516yU.getClass()) && (interfaceC645110PBy2 = (InterfaceC645110PBy) interfaceC20991516yU) != null) {
            interfaceC645110PBy2.LIZJ(z);
        }
        InterfaceC20991516yU interfaceC20991516yU2 = this.c;
        if (interfaceC20991516yU2 != null && InterfaceC645110PBy.class.isAssignableFrom(interfaceC20991516yU2.getClass()) && (interfaceC645110PBy = (InterfaceC645110PBy) interfaceC20991516yU2) != null) {
            interfaceC645110PBy.disableRemoteOrientation();
        }
    }

    @Override // X.InterfaceC20923716nY
    public void LJII(boolean z) {
        InterfaceC20991516yU interfaceC20991516yU = this.c;
        if (interfaceC20991516yU != null) {
            interfaceC20991516yU.LJII(z);
        }
        C20991316yS c20991316yS = this.i;
        if (c20991316yS != null) {
            HashMap<String, Object> mapLIZJ = c20991316yS.LIZJ();
            mapLIZJ.put("mute", String.valueOf(z));
            c20991316yS.LJI.LJIJ(c20991316yS.LIZLLL(), "mute_local_video", mapLIZJ, false);
        }
    }

    @Override // X.InterfaceC20923716nY
    public void LJJJJZI(String src) {
        Intrinsics.checkNotNullParameter(src, "src");
        this.j = true;
        InterfaceC20991516yU interfaceC20991516yU = this.c;
        if (interfaceC20991516yU != null) {
            interfaceC20991516yU.LJLLJ();
        }
        C20991316yS c20991316yS = this.i;
        if (c20991316yS != null) {
            String str = c20991316yS.LIZIZ;
            StringBuilder sb = StringBuilderCache.get();
            sb.append("startInteract src=");
            sb.append(src);
            ALogger.w(str, StringBuilderCache.release(sb));
            C20949616rj c20949616rj = c20991316yS.LJI;
            LiveTracingMonitorKt.EventModule eventModuleLIZLLL = c20991316yS.LIZLLL();
            HashMap<String, Object> mapLIZJ = c20991316yS.LIZJ();
            mapLIZJ.put("source", src);
            c20949616rj.LJIJ(eventModuleLIZLLL, "start_interact", mapLIZJ, false);
        }
    }

    @Override // X.InterfaceC20923716nY
    public void LJJZZIII(boolean z) {
        InterfaceC20991516yU interfaceC20991516yU;
        InterfaceC645110PBy interfaceC645110PBy;
        if (!isEngineOn()) {
            return;
        }
        C0P7H.K3.getClass();
        C0P7H c0p7h = C0P74.LIZIZ;
        if (c0p7h != null && (interfaceC20991516yU = this.c) != null && InterfaceC645110PBy.class.isAssignableFrom(interfaceC20991516yU.getClass()) && (interfaceC645110PBy = (InterfaceC645110PBy) interfaceC20991516yU) != null) {
            interfaceC645110PBy.LJJLJ(c0p7h, z);
        }
    }

    @Override // X.InterfaceC20923716nY
    public void LJLI(boolean z) {
        String str;
        InterfaceC20991516yU interfaceC20991516yU = this.c;
        if (interfaceC20991516yU != null) {
            interfaceC20991516yU.LJLI(z);
        }
        C20991316yS c20991316yS = this.i;
        if (c20991316yS != null && !C20936616pd.LJFF().LIZ("enable_remote_session_render")) {
            HashMap<String, Object> mapLIZJ = c20991316yS.LIZJ();
            if (z) {
                str = ProfileManager.VERSION;
            } else {
                str = "0";
            }
            mapLIZJ.put("enable", str);
            c20991316yS.LJI.LJIJ(c20991316yS.LIZLLL(), "enable_remote_session_render", mapLIZJ, false);
            if (z) {
                c20991316yS.LJI.LJIJ(LiveTracingMonitorKt.EventModule.PK, "mix_stream_in_advance", null, false);
            }
        }
    }

    @Override // X.InterfaceC20923716nY
    public void LLJLL(boolean z) {
        if (((Boolean) C0QEJ.LJII.getValue(null, C0QEJ.LIZ[6])).booleanValue()) {
            boolean z2 = !z;
            InterfaceC20991516yU interfaceC20991516yU = this.c;
            if (interfaceC20991516yU != null) {
                interfaceC20991516yU.LLIL(z, z2);
            }
        } else {
            InterfaceC20991516yU interfaceC20991516yU2 = this.c;
            if (interfaceC20991516yU2 != null) {
                interfaceC20991516yU2.LLIL(z, false);
            }
        }
        InterfaceC20991516yU interfaceC20991516yU3 = this.c;
        if (interfaceC20991516yU3 != null) {
            interfaceC20991516yU3.LIZLLL();
        }
    }

    /* JADX WARN: Type inference failed for: r0v4, types: [X.0P6L] */
    public C20991216yR(IRoom room) {
        Intrinsics.checkNotNullParameter(room, "room");
        this.b = room;
        this.f = new CopyOnWriteArrayList<>();
        TransmitHandler transmitHandler = new TransmitHandler();
        QmiHandler.setName2(transmitHandler, "AnchorRtcManager_<init>_rtcHandler");
        this.h = transmitHandler;
        this.i = new C20991316yS(room);
        this.r = new C0P70(this) { // from class: X.0P6L
            public final WeakReference<C0P70> b;

            {
                Intrinsics.checkNotNullParameter(this, "listener");
                this.b = new WeakReference<>(this);
            }

            @Override // X.C0P70
            public void LIZIZ(InterfaceC20991516yU interfaceC20991516yU, int i, long j, Exception exc) {
                C0P70 c0p70 = this.b.get();
                if (c0p70 != null) {
                    c0p70.LIZIZ(interfaceC20991516yU, i, j, exc);
                }
            }

            @Override // X.C0P70
            public void LJI(InterfaceC20991516yU interfaceC20991516yU, int i, long j, Object... params) {
                Intrinsics.checkNotNullParameter(params, "params");
                C0P70 c0p70 = this.b.get();
                if (c0p70 != null) {
                    c0p70.LJI(interfaceC20991516yU, i, j, Arrays.copyOf(params, params.length));
                }
            }
        };
        this.f4346t = new HashSet<>();
        this.u = new C20991416yT();
        this.v = new ArrayList<>();
        this.z = new C20988516y0();
        this.B = LazyKt__LazyJVMKt.lazy(new AObjectS521S0100000_43(this, 100));
    }

    @Override // X.InterfaceC20923716nY
    public void LJJJIL(C20993716yq streamMixer) {
        AbstractC643770P6u abstractC643770P6u;
        Intrinsics.checkNotNullParameter(streamMixer, "streamMixer");
        Object obj = streamMixer.LIZ;
        Object obj2 = null;
        if (obj instanceof InterfaceC406280Fpf) {
            if (!(obj instanceof AbstractC643770P6u)) {
                obj = null;
            }
            abstractC643770P6u = (AbstractC643770P6u) obj;
        } else {
            Object objLJ = ((InterfaceC20871816fB) C658270Pl8.LIZ(InterfaceC20871816fB.class)).getFactory().LJ(Reflection.getOrCreateKotlinClass(AbstractC643770P6u.class), streamMixer.LIZIZ);
            if (objLJ instanceof AbstractC643770P6u) {
                obj2 = objLJ;
            }
            abstractC643770P6u = (AbstractC643770P6u) obj2;
        }
        if (abstractC643770P6u == null) {
            return;
        }
        InterfaceC20944716qw interfaceC20944716qw = this.s;
        if (interfaceC20944716qw != null) {
            interfaceC20944716qw.t6(abstractC643770P6u);
        }
        InterfaceC20991516yU interfaceC20991516yU = this.c;
        if (interfaceC20991516yU != null) {
            interfaceC20991516yU.LIZLLL();
        }
    }

    /* JADX WARN: Multi-variable type inference failed */
    @Override // X.InterfaceC20923716nY
    public void LJL(C20993716yq c20993716yq) {
        InterfaceC20991516yU interfaceC20991516yU = this.c;
        if (interfaceC20991516yU != null) {
            C0P7C c0p7c = null;
            if (c20993716yq != null) {
                Object obj = c20993716yq.LIZ;
                if (obj instanceof InterfaceC406280Fpf) {
                    if (obj instanceof C0P7C) {
                        c0p7c = obj;
                    }
                    c0p7c = c0p7c;
                } else {
                    Object objLJ = ((InterfaceC20871816fB) C658270Pl8.LIZ(InterfaceC20871816fB.class)).getFactory().LJ(Reflection.getOrCreateKotlinClass(C0P7C.class), c20993716yq.LIZIZ);
                    if (objLJ instanceof C0P7C) {
                        c0p7c = objLJ;
                    }
                    c0p7c = c0p7c;
                }
            }
            interfaceC20991516yU.LJJIJLIJ(c0p7c);
        }
        C20991316yS c20991316yS = this.i;
        HashMap<String, Object> mapLIZJ = c20991316yS.LIZJ();
        mapLIZJ.put("mixOnClient", "0");
        c20991316yS.LJI.LJIJ(c20991316yS.LIZLLL(), "switch_mix_type", mapLIZJ, false);
        this.z.LIZ("switch_mix_type");
    }

    /* JADX WARN: Multi-variable type inference failed */
    @Override // X.InterfaceC20923716nY
    public void LLIIII(C20993716yq c20993716yq) {
        InterfaceC645110PBy interfaceC645110PBy;
        InterfaceC20991516yU interfaceC20991516yU = this.c;
        if (interfaceC20991516yU != null) {
            C0P7N c0p7n = null;
            if (InterfaceC645110PBy.class.isAssignableFrom(interfaceC20991516yU.getClass()) && (interfaceC645110PBy = (InterfaceC645110PBy) interfaceC20991516yU) != null) {
                if (c20993716yq != null) {
                    Object obj = c20993716yq.LIZ;
                    if (obj instanceof InterfaceC406280Fpf) {
                        if (obj instanceof C0P7N) {
                            c0p7n = obj;
                        }
                        c0p7n = c0p7n;
                    } else {
                        Object objLJ = ((InterfaceC20871816fB) C658270Pl8.LIZ(InterfaceC20871816fB.class)).getFactory().LJ(Reflection.getOrCreateKotlinClass(C0P7N.class), c20993716yq.LIZIZ);
                        if (objLJ instanceof C0P7N) {
                            c0p7n = objLJ;
                        }
                        c0p7n = c0p7n;
                    }
                }
                interfaceC645110PBy.LJJJJJ(c0p7n);
            }
        }
    }

    @Override // X.InterfaceC20923716nY
    public void LJJIJ(String rtcExtInfo) {
        long jLIZIZ;
        InterfaceC20993416yn rtcEngine;
        Intrinsics.checkNotNullParameter(rtcExtInfo, "rtcExtInfo");
        try {
            JSONObject jSONObject = JSONObjectProtectorUtils.getJSONObject(new JSONObject(rtcExtInfo), "live_rtc_engine_config");
            String string = JSONObjectProtectorUtils.getString(jSONObject, "rtc_token");
            String string2 = JSONObjectProtectorUtils.getString(jSONObject, "rtc_user_id");
            this.p = true;
            InterfaceC20991516yU interfaceC20991516yU = this.c;
            if (interfaceC20991516yU != null && (rtcEngine = interfaceC20991516yU.getRtcEngine()) != null) {
                Intrinsics.checkNotNull(string);
                Intrinsics.checkNotNull(string2);
                jLIZIZ = rtcEngine.LIZIZ(string, string2);
            } else {
                jLIZIZ = -1005;
            }
            StringBuilder sb = StringBuilderCache.get();
            sb.append("login token:");
            sb.append(string);
            sb.append(" userId:");
            sb.append(string2);
            sb.append(" code:");
            sb.append(jLIZIZ);
            C21223317um.LIZJ(4, "AnchorRtcManager", StringBuilderCache.release(sb), null);
            this.i.LJIIL(jLIZIZ);
        } catch (JSONException e) {
            CatcherTrace.reportThrowable(e, "c.b.a.l.rev4.rt.anc20", "log", "org/json/JSONException", ProfileManager.VERSION);
            StringBuilder sb2 = StringBuilderCache.get();
            sb2.append("login json exception ");
            sb2.append(e.getMessage());
            C21223317um.LIZJ(4, "AnchorRtcManager", StringBuilderCache.release(sb2), null);
        }
    }

    @Override // X.InterfaceC20923716nY
    public void LLJLLL(boolean z) {
        InterfaceC645110PBy interfaceC645110PBy;
        Integer numValueOf;
        InterfaceC645110PBy interfaceC645110PBy2;
        if (!isEngineOn()) {
            return;
        }
        String strValueOf = String.valueOf(this.b.getRoomId());
        for (C20991716yW c20991716yW : LJJIFFI().LJIIIZ()) {
            if (z) {
                if (c20991716yW.LIZ() == 1) {
                    continue;
                } else {
                    Integer num = c20991716yW.LJIIL;
                    if (num == null) {
                        c20991716yW.LJIIL = 1;
                    } else {
                        c20991716yW.LJIIL = Integer.valueOf(num.intValue() | 1);
                    }
                    C0P7H.K3.getClass();
                    C0P7H c0p7h = C0P74.LIZIZ;
                    if (c0p7h == null) {
                        return;
                    }
                    Object objLIZJ = ((InterfaceC20871816fB) C658270Pl8.LIZ(InterfaceC20871816fB.class)).getFactory().LIZJ(Reflection.getOrCreateKotlinClass(C0P7U.class), new C0P6P(strValueOf, c20991716yW.LIZ, c0p7h));
                    if (!(objLIZJ instanceof C0P7U)) {
                        objLIZJ = null;
                    }
                    C0P7U c0p7u = (C0P7U) objLIZJ;
                    if (c0p7u == null) {
                        return;
                    }
                    InterfaceC20991516yU interfaceC20991516yU = this.c;
                    if (interfaceC20991516yU != null && InterfaceC645110PBy.class.isAssignableFrom(interfaceC20991516yU.getClass()) && (interfaceC645110PBy = (InterfaceC645110PBy) interfaceC20991516yU) != null) {
                        interfaceC645110PBy.LLIIJLIL(c0p7u, true);
                    }
                }
            } else if (c20991716yW.LIZ() == 2) {
                continue;
            } else {
                Integer num2 = c20991716yW.LJIIL;
                if (num2 != null) {
                    numValueOf = Integer.valueOf(num2.intValue() & (-2));
                } else {
                    numValueOf = null;
                }
                c20991716yW.LJIIL = numValueOf;
                C0P7H.K3.getClass();
                C0P7H c0p7h2 = C0P74.LIZIZ;
                if (c0p7h2 == null) {
                    return;
                }
                Object objLIZJ2 = ((InterfaceC20871816fB) C658270Pl8.LIZ(InterfaceC20871816fB.class)).getFactory().LIZJ(Reflection.getOrCreateKotlinClass(C0P7U.class), new C0P6P(strValueOf, c20991716yW.LIZ, c0p7h2));
                if (!(objLIZJ2 instanceof C0P7U)) {
                    objLIZJ2 = null;
                }
                C0P7U c0p7u2 = (C0P7U) objLIZJ2;
                if (c0p7u2 == null) {
                    return;
                }
                InterfaceC20991516yU interfaceC20991516yU2 = this.c;
                if (interfaceC20991516yU2 != null && InterfaceC645110PBy.class.isAssignableFrom(interfaceC20991516yU2.getClass()) && (interfaceC645110PBy2 = (InterfaceC645110PBy) interfaceC20991516yU2) != null) {
                    interfaceC645110PBy2.LLIIJLIL(c0p7u2, false);
                }
            }
        }
    }

    public static void LLLJ(Function1 function1, Object obj) {
        function1.invoke(obj);
    }

    @Override // X.InterfaceC20923716nY
    public void LJJJLIIL(LiveTracingMonitorKt.EventModule eventModule, InterfaceC20949716rk filter) {
        Intrinsics.checkNotNullParameter(eventModule, "eventModule");
        Intrinsics.checkNotNullParameter(filter, "filter");
        C20991316yS c20991316yS = this.i;
        c20991316yS.getClass();
        C20949616rj c20949616rj = c20991316yS.LJI;
        c20949616rj.getClass();
        c20949616rj.LIZJ.put(eventModule, filter);
    }

    public void LLFFF(String roomId, String token) {
        Intrinsics.checkNotNullParameter(roomId, "roomId");
        Intrinsics.checkNotNullParameter(token, "token");
        InterfaceC20991516yU interfaceC20991516yU = this.c;
        if (interfaceC20991516yU != null) {
            interfaceC20991516yU.LLFFF(roomId, token);
        }
    }

    @Override // X.InterfaceC20923716nY
    public void LLJZIJLIL(String interactId, boolean z) {
        Intrinsics.checkNotNullParameter(interactId, "interactId");
        C20991416yT c20991416yT = this.u;
        c20991416yT.getClass();
        C20991716yW c20991716yWLJIIIIZZ = c20991416yT.LJIIIIZZ(interactId);
        if (c20991716yWLJIIIIZZ != null) {
            c20991716yWLJIIIIZZ.LJIIIZ = z;
        }
    }

    @Override // X.InterfaceC20923716nY
    public void LJLJLJ(boolean z, String reason) {
        InterfaceC20989816yD liveCore;
        Intrinsics.checkNotNullParameter(reason, "reason");
        InterfaceC20991516yU interfaceC20991516yU = this.c;
        if (interfaceC20991516yU != null) {
            interfaceC20991516yU.LJLJLJ(z, reason);
        }
        InterfaceC20993116yk interfaceC20993116yk = this.d;
        if (interfaceC20993116yk != null && (liveCore = interfaceC20993116yk.getLiveCore()) != null) {
            liveCore.setAudioMute(z);
        }
        C20991316yS c20991316yS = this.i;
        c20991316yS.getClass();
        HashMap<String, Object> mapLIZJ = c20991316yS.LIZJ();
        mapLIZJ.put("mute", String.valueOf(z));
        mapLIZJ.put(MiPushCommandMessage.KEY_REASON, reason);
        c20991316yS.LJI.LJIJ(c20991316yS.LIZLLL(), "muteLocalAudio", mapLIZJ, false);
    }

    @Override // X.InterfaceC20923716nY
    public long LLFII(String uid, String message) {
        long jLIZ;
        InterfaceC20993416yn rtcEngine;
        Intrinsics.checkNotNullParameter(uid, "uid");
        Intrinsics.checkNotNullParameter(message, "message");
        C0P7G.F3.getClass();
        C0P7G c0p7g = C0P73.LIZIZ;
        if (c0p7g == null) {
            return 0L;
        }
        InterfaceC20991516yU interfaceC20991516yU = this.c;
        if (interfaceC20991516yU != null && (rtcEngine = interfaceC20991516yU.getRtcEngine()) != null) {
            jLIZ = rtcEngine.LIZ(uid, message, c0p7g);
        } else {
            jLIZ = -3;
        }
        C20991316yS c20991316yS = this.i;
        c20991316yS.getClass();
        c20991316yS.LJI.LJIJJLI(c20991316yS.LIZLLL(), "send_msg_outside", uid, c20991316yS.LIZJ(), (int) jLIZ, "");
        return jLIZ;
    }

    public static Unit LLLIZZ(C20991216yR c20991216yR, Long l) {
        C20991316yS c20991316yS = c20991216yR.i;
        ALogger.w(c20991316yS.LIZIZ, "startRtcTimeOut");
        c20991316yS.LJI.LJIJ(c20991316yS.LIZLLL(), "start_time_out", c20991316yS.LIZJ(), false);
        Iterator<InterfaceC20991816yX> it = c20991216yR.f.iterator();
        Intrinsics.checkNotNullExpressionValue(it, "iterator(...)");
        while (it.hasNext()) {
            InterfaceC20991816yX next = it.next();
            if (next != null) {
                next.LJII(10001L, new IllegalStateException("start time out"));
            }
        }
        return Unit.INSTANCE;
    }

    @Override // X.InterfaceC20923716nY
    public void LJJJJI(String interactId, boolean z) {
        String str;
        Intrinsics.checkNotNullParameter(interactId, "interactId");
        StringBuilder sb = StringBuilderCache.get();
        sb.append("enableRemoteVideoRender ");
        sb.append(interactId);
        sb.append(' ');
        sb.append(z);
        sb.append(' ');
        if (!isEngineOn()) {
            str = "rtcOff";
        } else {
            str = "";
        }
        sb.append(str);
        ALogger.w("AnchorRtcManager", StringBuilderCache.release(sb));
        InterfaceC20991516yU interfaceC20991516yU = this.c;
        if (interfaceC20991516yU != null) {
            interfaceC20991516yU.LL(interactId, !z);
        }
        C20991416yT c20991416yT = this.u;
        c20991416yT.getClass();
        C20991716yW c20991716yWLJIIIIZZ = c20991416yT.LJIIIIZZ(interactId);
        if (c20991716yWLJIIIIZZ != null) {
            c20991716yWLJIIIIZZ.LJIIJ = Boolean.valueOf(z);
        }
    }

    @Override // X.InterfaceC20923716nY
    public void LLIIJI(boolean z, String reason) {
        long jEc;
        Intrinsics.checkNotNullParameter(reason, "reason");
        InterfaceC1663606Wp pkService = ((InterfaceC21047317Hw) C1486650ogG.LIZJ(InterfaceC20897416jJ.class)).getPkService();
        if (pkService != null) {
            jEc = pkService.Ec();
            if (jEc <= 0) {
            }
            C20991316yS c20991316yS = this.i;
            StringBuilder sb = StringBuilderCache.get();
            sb.append(reason);
            sb.append(", punishRemainTime = ");
            sb.append(jEc);
            String reason2 = StringBuilderCache.release(sb);
            c20991316yS.getClass();
            Intrinsics.checkNotNullParameter(reason2, "reason");
            HashMap<String, Object> mapLIZJ = c20991316yS.LIZJ();
            mapLIZJ.put("enable", String.valueOf(z));
            mapLIZJ.put(MiPushCommandMessage.KEY_REASON, reason2);
            c20991316yS.LJI.LJIJ(c20991316yS.LIZLLL(), "switch_audio", mapLIZJ, false);
        }
        jEc = 0;
        InterfaceC20991516yU interfaceC20991516yU = this.c;
        if (interfaceC20991516yU != null) {
            interfaceC20991516yU.LJJI(z);
        }
        C20991316yS c20991316yS2 = this.i;
        StringBuilder sb2 = StringBuilderCache.get();
        sb2.append(reason);
        sb2.append(", punishRemainTime = ");
        sb2.append(jEc);
        String reason22 = StringBuilderCache.release(sb2);
        c20991316yS2.getClass();
        Intrinsics.checkNotNullParameter(reason22, "reason");
        HashMap<String, Object> mapLIZJ2 = c20991316yS2.LIZJ();
        mapLIZJ2.put("enable", String.valueOf(z));
        mapLIZJ2.put(MiPushCommandMessage.KEY_REASON, reason22);
        c20991316yS2.LJI.LJIJ(c20991316yS2.LIZLLL(), "switch_audio", mapLIZJ2, false);
    }

    @Override // X.InterfaceC20923716nY
    public void LLJJL(String uid, C20993716yq c20993716yq) {
        C0P7N c0p7n;
        InterfaceC20991516yU interfaceC20991516yU;
        InterfaceC645110PBy interfaceC645110PBy;
        Intrinsics.checkNotNullParameter(uid, "uid");
        if (c20993716yq != null) {
            Object obj = c20993716yq.LIZ;
            if (obj instanceof InterfaceC406280Fpf) {
                if (!(obj instanceof C0P7N)) {
                    obj = null;
                }
                c0p7n = (C0P7N) obj;
            } else {
                Object objLJ = ((InterfaceC20871816fB) C658270Pl8.LIZ(InterfaceC20871816fB.class)).getFactory().LJ(Reflection.getOrCreateKotlinClass(C0P7N.class), c20993716yq.LIZIZ);
                if (!(objLJ instanceof C0P7N)) {
                    objLJ = null;
                }
                c0p7n = (C0P7N) objLJ;
            }
            if (c0p7n != null && (interfaceC20991516yU = this.c) != null && InterfaceC645110PBy.class.isAssignableFrom(interfaceC20991516yU.getClass()) && (interfaceC645110PBy = (InterfaceC645110PBy) interfaceC20991516yU) != null) {
                interfaceC645110PBy.LJLIL(uid, c0p7n);
            }
        }
    }

    public void LLLJL(boolean z, String reason) {
        Intrinsics.checkNotNullParameter(reason, "reason");
        StringBuilder sb = StringBuilderCache.get();
        sb.append("muteAllRemoteAudio ");
        sb.append(z);
        sb.append(", reason=");
        sb.append(reason);
        sb.append(" rtcOn=");
        sb.append(isEngineOn());
        ALogger.w("AnchorRtcManager", StringBuilderCache.release(sb));
        InterfaceC20991516yU interfaceC20991516yU = this.c;
        if (interfaceC20991516yU != null) {
            interfaceC20991516yU.LLJI(z);
        }
        C20991316yS c20991316yS = this.i;
        if (c20991316yS != null) {
            HashMap<String, Object> mapLIZJ = c20991316yS.LIZJ();
            mapLIZJ.put("mute", String.valueOf(z));
            mapLIZJ.put(MiPushCommandMessage.KEY_REASON, reason);
            c20991316yS.LJI.LJIJ(c20991316yS.LIZLLL(), "mute_all_remote_audio", mapLIZJ, false);
        }
        Iterator<C20991716yW> it = this.u.LIZ.iterator();
        while (it.hasNext()) {
            it.next().LJFF = z;
        }
    }

    public void LLLL(boolean z, String reason) {
        Intrinsics.checkNotNullParameter(reason, "reason");
        InterfaceC20991516yU interfaceC20991516yU = this.c;
        if (interfaceC20991516yU != null) {
            interfaceC20991516yU.LJLZ(z);
        }
        C20991316yS c20991316yS = this.i;
        if (c20991316yS != null) {
            HashMap<String, Object> mapLIZJ = c20991316yS.LIZJ();
            mapLIZJ.put("mute", String.valueOf(z));
            mapLIZJ.put(MiPushCommandMessage.KEY_REASON, reason);
            c20991316yS.LJI.LJIJ(c20991316yS.LIZLLL(), "mute_all_remote_video", mapLIZJ, false);
        }
        Iterator<C20991716yW> it = this.u.LIZ.iterator();
        while (it.hasNext()) {
            it.next().LJI = z;
        }
    }

    @Override // X.InterfaceC20923716nY
    public void LJIJJ(String str, String src) {
        InterfaceC20989816yD interfaceC20989816yDLLLII;
        Intrinsics.checkNotNullParameter(src, "src");
        StringBuilder sb = StringBuilderCache.get();
        sb.append("updateRtcExtInfo ");
        sb.append(str);
        ALogger.w("AnchorRtcManager", StringBuilderCache.release(sb));
        InterfaceC20989816yD interfaceC20989816yDLLLII2 = LLLII();
        Boolean boolValueOf = null;
        if (interfaceC20989816yDLLLII2 != null) {
            boolValueOf = Boolean.valueOf(interfaceC20989816yDLLLII2.isEnableMixer(false));
        }
        if (!Intrinsics.areEqual(boolValueOf, Boolean.TRUE) && (interfaceC20989816yDLLLII = LLLII()) != null) {
            interfaceC20989816yDLLLII.enableMixer(false, true);
        }
        this.x = str;
        if (str != null) {
            if (str.length() == 0) {
                this.i.LJFF(src);
                if (str == null) {
                    return;
                }
            }
            if (str.length() > 0) {
                InterfaceC20991516yU interfaceC20991516yU = this.c;
                if (interfaceC20991516yU != null) {
                    interfaceC20991516yU.LJIIIIZZ(str);
                }
                C20991316yS c20991316yS = this.i;
                if (c20991316yS != null) {
                    HashMap<String, Object> mapLIZJ = c20991316yS.LIZJ();
                    mapLIZJ.put("rtc_params", str);
                    c20991316yS.LJI.LJIJ(c20991316yS.LIZLLL(), "update_rtc_params", mapLIZJ, false);
                }
                this.z.LIZ("switch_resolution");
                LJIL(str, src, 0, 0, null);
            }
        }
    }

    @Override // X.InterfaceC20923716nY
    public void LJIJJLI(String str, String src) {
        Integer numValueOf;
        InterfaceC20989816yD interfaceC20989816yDLLLII;
        InterfaceC20946016r9 interfaceC20946016r9LJIILLIIL;
        InterfaceC20946016r9 interfaceC20946016r9LJIILLIIL2;
        Intrinsics.checkNotNullParameter(src, "src");
        if (TextUtils.isEmpty(str)) {
            return;
        }
        C20991616yV c20991616yV = C20991616yV.LIZ;
        c20991616yV.getClass();
        ReadOnlyProperty readOnlyProperty = C20991616yV.LIZLLL;
        KProperty<?>[] kPropertyArr = C20991616yV.LIZIZ;
        if (((Boolean) readOnlyProperty.getValue(c20991616yV, kPropertyArr[1])).booleanValue() && (this.c == null || !isEngineOn())) {
            return;
        }
        this.y = str;
        if ((!((Boolean) C20991616yV.LJFF.getValue(c20991616yV, kPropertyArr[3])).booleanValue() || this.f4345m) && str != null && str.length() > 0 && 1 != 0) {
            InterfaceC20989816yD interfaceC20989816yDLLLII2 = LLLII();
            if (interfaceC20989816yDLLLII2 != null && (interfaceC20946016r9LJIILLIIL2 = interfaceC20989816yDLLLII2.LJIILLIIL()) != null) {
                numValueOf = Integer.valueOf(interfaceC20946016r9LJIILLIIL2.getAudioBitrate());
            } else {
                numValueOf = null;
            }
            StringBuilder sb = StringBuilderCache.get();
            sb.append("updateLiveCoreExtInfo ");
            sb.append(str);
            ALogger.w("AnchorRtcManager", StringBuilderCache.release(sb));
            C20991316yS c20991316yS = this.i;
            HashMap<String, Object> mapLIZJ = c20991316yS.LIZJ();
            mapLIZJ.put("liveCore", str);
            mapLIZJ.put("update_src", src);
            c20991316yS.LJI.LJIJ(c20991316yS.LIZLLL(), "update_live_core", mapLIZJ, false);
            InterfaceC20991516yU interfaceC20991516yU = this.c;
            if (interfaceC20991516yU != null) {
                interfaceC20991516yU.updateSdkParams(str);
            }
            InterfaceC20989816yD interfaceC20989816yDLLLII3 = LLLII();
            if (interfaceC20989816yDLLLII3 != null) {
                interfaceC20989816yDLLLII3.updateSdkParams(str);
            }
            LLJJLIIIJLLLLLLLZ(str, src, null);
            if (numValueOf != null && (interfaceC20989816yDLLLII = LLLII()) != null && (interfaceC20946016r9LJIILLIIL = interfaceC20989816yDLLLII.LJIILLIIL()) != null) {
                if (numValueOf.intValue() != interfaceC20946016r9LJIILLIIL.getAudioBitrate()) {
                    this.w = numValueOf;
                }
            }
        }
    }

    @Override // X.InterfaceC20923716nY
    public void LJZ(String str, boolean z) {
        Integer numValueOf;
        InterfaceC20991516yU interfaceC20991516yU;
        InterfaceC645110PBy interfaceC645110PBy;
        InterfaceC20991516yU interfaceC20991516yU2;
        InterfaceC645110PBy interfaceC645110PBy2;
        if (!isEngineOn()) {
            return;
        }
        String strValueOf = String.valueOf(this.b.getRoomId());
        C20991716yW c20991716yWLJIIIIZZ = LJJIFFI().LJIIIIZZ(str);
        if (c20991716yWLJIIIIZZ != null) {
            if (z) {
                if (c20991716yWLJIIIIZZ.LIZ() != 1) {
                    Integer num = c20991716yWLJIIIIZZ.LJIIL;
                    if (num == null) {
                        c20991716yWLJIIIIZZ.LJIIL = 1;
                    } else {
                        c20991716yWLJIIIIZZ.LJIIL = Integer.valueOf(num.intValue() | 1);
                    }
                    C0P7H.K3.getClass();
                    C0P7H c0p7h = C0P74.LIZIZ;
                    if (c0p7h == null) {
                        return;
                    }
                    Object objLIZJ = ((InterfaceC20871816fB) C658270Pl8.LIZ(InterfaceC20871816fB.class)).getFactory().LIZJ(Reflection.getOrCreateKotlinClass(C0P7U.class), new C0P6P(strValueOf, c20991716yWLJIIIIZZ.LIZ, c0p7h));
                    if (!(objLIZJ instanceof C0P7U)) {
                        objLIZJ = null;
                    }
                    C0P7U c0p7u = (C0P7U) objLIZJ;
                    if (c0p7u != null && (interfaceC20991516yU2 = this.c) != null && InterfaceC645110PBy.class.isAssignableFrom(interfaceC20991516yU2.getClass()) && (interfaceC645110PBy2 = (InterfaceC645110PBy) interfaceC20991516yU2) != null) {
                        interfaceC645110PBy2.LLIIJLIL(c0p7u, true);
                        return;
                    }
                    return;
                }
                return;
            }
            if (c20991716yWLJIIIIZZ.LIZ() != 2) {
                Integer num2 = c20991716yWLJIIIIZZ.LJIIL;
                if (num2 != null) {
                    numValueOf = Integer.valueOf(num2.intValue() & (-2));
                } else {
                    numValueOf = null;
                }
                c20991716yWLJIIIIZZ.LJIIL = numValueOf;
                C0P7H.K3.getClass();
                C0P7H c0p7h2 = C0P74.LIZIZ;
                if (c0p7h2 == null) {
                    return;
                }
                Object objLIZJ2 = ((InterfaceC20871816fB) C658270Pl8.LIZ(InterfaceC20871816fB.class)).getFactory().LIZJ(Reflection.getOrCreateKotlinClass(C0P7U.class), new C0P6P(strValueOf, c20991716yWLJIIIIZZ.LIZ, c0p7h2));
                if (!(objLIZJ2 instanceof C0P7U)) {
                    objLIZJ2 = null;
                }
                C0P7U c0p7u2 = (C0P7U) objLIZJ2;
                if (c0p7u2 != null && (interfaceC20991516yU = this.c) != null && InterfaceC645110PBy.class.isAssignableFrom(interfaceC20991516yU.getClass()) && (interfaceC645110PBy = (InterfaceC645110PBy) interfaceC20991516yU) != null) {
                    interfaceC645110PBy.LLIIJLIL(c0p7u2, false);
                }
            }
        }
    }

    @Override // X.InterfaceC20923716nY
    public void LLJJJIL(long j, String reqFrom) {
        Intrinsics.checkNotNullParameter(reqFrom, "reqFrom");
        Iterator<C0PA4> it = this.v.iterator();
        Intrinsics.checkNotNullExpressionValue(it, "iterator(...)");
        while (it.hasNext()) {
            C0PA4 next = it.next();
            Intrinsics.checkNotNullExpressionValue(next, "next(...)");
            if (Intrinsics.areEqual(next.getRoomId(), String.valueOf(j))) {
                it.remove();
            }
        }
        C20991316yS c20991316yS = this.i;
        ArrayList<C0PA4> forwardRoomList = this.v;
        c20991316yS.getClass();
        Intrinsics.checkNotNullParameter(forwardRoomList, "forwardRoomList");
        HashMap<String, Object> mapLIZJ = c20991316yS.LIZJ();
        mapLIZJ.put("remove_roomid", String.valueOf(j));
        ArrayList arrayList = new ArrayList(CollectionsKt__IterablesKt.collectionSizeOrDefault(forwardRoomList, 10));
        Iterator<C0PA4> it2 = forwardRoomList.iterator();
        while (it2.hasNext()) {
            arrayList.add(it2.next().getRoomId());
        }
        mapLIZJ.put("forward_rooms", arrayList.toString());
        mapLIZJ.put("req_from", reqFrom);
        c20991316yS.LJI.LJIJ(c20991316yS.LIZLLL(), "update_stop_forward_stream", mapLIZJ, false);
        InterfaceC20991516yU interfaceC20991516yU = this.c;
        if (interfaceC20991516yU != null) {
            interfaceC20991516yU.LJJJJL(this.v);
        }
        StringBuilder sb = new StringBuilder("stopForwardStreamTo ");
        sb.append(j);
        sb.append(", reqFrom=");
        sb.append(reqFrom);
        sb.append(" forwardRoomInfoList=");
        ArrayList<C0PA4> arrayList2 = this.v;
        ArrayList arrayList3 = new ArrayList(CollectionsKt__IterablesKt.collectionSizeOrDefault(arrayList2, 10));
        Iterator<C0PA4> it3 = arrayList2.iterator();
        while (it3.hasNext()) {
            arrayList3.add(it3.next().getRoomId());
        }
        sb.append(arrayList3);
        ALogger.e("AnchorRtcManager", sb.toString());
    }

    @Override // X.InterfaceC20923716nY
    public void LJZL(String reqSrc, boolean z) {
        long jEc;
        Boolean boolValueOf;
        boolean zK;
        InterfaceC20993116yk interfaceC20993116yk;
        InterfaceC20993116yk interfaceC20993116yk2;
        InterfaceC20993116yk interfaceC20993116yk3;
        InterfaceC20989816yD liveCore;
        InterfaceC20991516yU interfaceC20991516yU;
        Intrinsics.checkNotNullParameter(reqSrc, "reqSrc");
        InterfaceC1663606Wp pkService = ((InterfaceC21047317Hw) C1486650ogG.LIZJ(InterfaceC20897416jJ.class)).getPkService();
        if (pkService != null) {
            jEc = pkService.Ec();
        } else {
            jEc = 0;
        }
        StringBuilder sb = StringBuilderCache.get();
        sb.append("stopEngine reqSrc = ");
        sb.append(reqSrc);
        sb.append(", videoXplayRunning: ");
        sb.append(z);
        sb.append(", punishRemainTime = ");
        sb.append(jEc);
        sb.append(",realAudioMute = ");
        InterfaceC20993116yk interfaceC20993116yk4 = this.d;
        if (interfaceC20993116yk4 != null) {
            boolValueOf = Boolean.valueOf(interfaceC20993116yk4.k());
        } else {
            boolValueOf = null;
        }
        sb.append(boolValueOf);
        ALogger.w("AnchorRtcManager", StringBuilderCache.release(sb));
        this.l = false;
        this.o = false;
        this.f4345m = false;
        this.n = false;
        C20991316yS c20991316yS = this.i;
        InterfaceC20993116yk interfaceC20993116yk5 = this.d;
        if (interfaceC20993116yk5 != null) {
            zK = interfaceC20993116yk5.k();
        } else {
            zK = false;
        }
        c20991316yS.getClass();
        HashMap<String, Object> mapLIZJ = c20991316yS.LIZJ();
        mapLIZJ.put("req_src", reqSrc);
        mapLIZJ.put("punish_remain_time", Long.valueOf(jEc));
        mapLIZJ.put("real_audio_mute", Boolean.valueOf(zK));
        c20991316yS.LJI.LJIJ(c20991316yS.LIZLLL(), "stop_interact_streaming", mapLIZJ, false);
        if (this.c == null) {
            C20991316yS c20991316yS2 = this.i;
            c20991316yS2.getClass();
            LinkedHashMap linkedHashMap = new LinkedHashMap();
            linkedHashMap.put("req_src", reqSrc);
            c20991316yS2.LJI.LJIJ(c20991316yS2.LIZLLL(), "trace_null_client", linkedHashMap, false);
        }
        InterfaceC20991516yU interfaceC20991516yU2 = this.c;
        if (interfaceC20991516yU2 != null) {
            interfaceC20991516yU2.LJJLIIIJJIZ();
        }
        InterfaceC20991516yU interfaceC20991516yU3 = this.c;
        if (interfaceC20991516yU3 != null) {
            interfaceC20991516yU3.stop(z);
        }
        InterfaceC20991516yU interfaceC20991516yU4 = this.c;
        if (interfaceC20991516yU4 != null) {
            interfaceC20991516yU4.dispose();
        }
        InterfaceC20991516yU interfaceC20991516yU5 = this.c;
        if (interfaceC20991516yU5 != null) {
            interfaceC20991516yU5.LJJLIIIIJ(null);
        }
        C20991616yV c20991616yV = C20991616yV.LIZ;
        c20991616yV.getClass();
        if (((Boolean) C20991616yV.LJ.getValue(c20991616yV, C20991616yV.LIZIZ[2])).booleanValue() && (interfaceC20991516yU = this.c) != null) {
            interfaceC20991516yU.LLII(false);
        }
        this.c = null;
        if (jEc > 0 && (((interfaceC20993116yk2 = this.d) == null || !interfaceC20993116yk2.k()) && (interfaceC20993116yk3 = this.d) != null && (liveCore = interfaceC20993116yk3.getLiveCore()) != null)) {
            liveCore.setAudioMute(false);
        }
        if (!z) {
            if (((Boolean) C0QEJ.LJI.getValue(null, C0QEJ.LIZ[5])).booleanValue() && (interfaceC20993116yk = this.d) != null) {
                InterfaceC636780OrZ interfaceC636780OrZLLIIIZ = interfaceC20993116yk.LLIIIZ();
                if (interfaceC636780OrZLLIIIZ != null) {
                    interfaceC636780OrZLLIIIZ.LJLJL();
                }
            } else {
                InterfaceC20989816yD interfaceC20989816yDLLLII = LLLII();
                if (interfaceC20989816yDLLLII != null) {
                    interfaceC20989816yDLLLII.LJLJL();
                }
            }
        }
        InterfaceC20989816yD interfaceC20989816yDLLLII2 = LLLII();
        if (interfaceC20989816yDLLLII2 != null) {
            interfaceC20989816yDLLLII2.LJLJL();
        }
        long jCurrentTimeMillis = System.currentTimeMillis();
        C20991316yS c20991316yS3 = this.i;
        HashMap<String, Object> mapLIZJ2 = c20991316yS3.LIZJ();
        mapLIZJ2.put("duration", Long.valueOf(System.currentTimeMillis() - jCurrentTimeMillis));
        c20991316yS3.LJI.LJIJJLI(c20991316yS3.LIZLLL(), "did_leave_channel", "", mapLIZJ2, 0, "");
        String str = c20991316yS3.LIZIZ;
        StringBuilder sb2 = StringBuilderCache.get();
        sb2.append("onRtcEndSuccess cost ");
        sb2.append(System.currentTimeMillis() - jCurrentTimeMillis);
        sb2.append("ms");
        ALogger.w(str, StringBuilderCache.release(sb2));
        InterfaceC20991516yU interfaceC20991516yU6 = this.c;
        if (interfaceC20991516yU6 != null) {
            interfaceC20991516yU6.LJLIIIL();
        }
        Disposable disposable = this.g;
        if (disposable != null) {
            disposable.dispose();
        }
        Disposable disposable2 = this.g;
        if (disposable2 != null) {
            disposable2.dispose();
        }
        this.f.clear();
        HashSet<String> hashSet = this.f4346t;
        if (hashSet != null) {
            hashSet.clear();
        }
        C20991416yT c20991416yT = this.u;
        StringBuilder sb3 = StringBuilderCache.get();
        sb3.append("stopEngine_");
        sb3.append(reqSrc);
        c20991416yT.LIZIZ(StringBuilderCache.release(sb3));
    }

    @Override // X.InterfaceC20923716nY
    public void LLIIZ(C316830CNi c316830CNi, String source) {
        InterfaceC20991516yU interfaceC20991516yU;
        InterfaceC20989816yD interfaceC20989816yD;
        IConfig config;
        Intrinsics.checkNotNullParameter(source, "source");
        StringBuilder sb = StringBuilderCache.get();
        sb.append("setClient source=");
        sb.append(source);
        sb.append(", ");
        sb.append(c316830CNi);
        C21223317um.LIZJ(4, "AnchorRtcManager", StringBuilderCache.release(sb), null);
        if (c316830CNi != null) {
            C20993716yq c20993716yq = c316830CNi.LIZ;
            if (c20993716yq != null) {
                Object obj = c20993716yq.LIZ;
                if (obj instanceof InterfaceC406280Fpf) {
                    if (!(obj instanceof InterfaceC20991516yU)) {
                        obj = null;
                    }
                    interfaceC20991516yU = (InterfaceC20991516yU) obj;
                } else {
                    Object objLJ = ((InterfaceC20871816fB) C658270Pl8.LIZ(InterfaceC20871816fB.class)).getFactory().LJ(Reflection.getOrCreateKotlinClass(InterfaceC20991516yU.class), c20993716yq.LIZIZ);
                    if (!(objLJ instanceof InterfaceC20991516yU)) {
                        objLJ = null;
                    }
                    interfaceC20991516yU = (InterfaceC20991516yU) objLJ;
                }
            } else {
                interfaceC20991516yU = null;
            }
            HashMap<String, Object> mapLIZIZ = C20878516gG.LIZIZ(c316830CNi.LIZJ);
            C20993716yq c20993716yq2 = c316830CNi.LIZLLL;
            if (c20993716yq2 != null) {
                Object obj2 = c20993716yq2.LIZ;
                if (obj2 instanceof InterfaceC406280Fpf) {
                    if (!(obj2 instanceof InterfaceC20989816yD)) {
                        obj2 = null;
                    }
                    interfaceC20989816yD = (InterfaceC20989816yD) obj2;
                } else {
                    Object objLJ2 = ((InterfaceC20871816fB) C658270Pl8.LIZ(InterfaceC20871816fB.class)).getFactory().LJ(Reflection.getOrCreateKotlinClass(InterfaceC20989816yD.class), c20993716yq2.LIZIZ);
                    if (!(objLJ2 instanceof InterfaceC20989816yD)) {
                        objLJ2 = null;
                    }
                    interfaceC20989816yD = (InterfaceC20989816yD) objLJ2;
                }
            } else {
                interfaceC20989816yD = null;
            }
            C20991916yY c20991916yY = new C20991916yY(interfaceC20991516yU, c316830CNi.LIZIZ, mapLIZIZ, interfaceC20989816yD, c316830CNi.LJ);
            this.c = c20991916yY.LIZ;
            this.e = c20991916yY.LIZLLL;
            this.l = c20991916yY.LIZIZ;
            C20991416yT c20991416yT = this.u;
            Map<String, Object> remoteViewMap = c20991916yY.LIZJ;
            c20991416yT.getClass();
            Intrinsics.checkNotNullParameter(remoteViewMap, "remoteViewMap");
            StringBuilder sb2 = StringBuilderCache.get();
            sb2.append("onSetAnchorClient remoteViewMap=");
            sb2.append(remoteViewMap);
            sb2.append(" current=");
            sb2.append(c20991416yT.LIZ);
            String msg = StringBuilderCache.release(sb2);
            Intrinsics.checkNotNullParameter(msg, "msg");
            ALogger.w("ttlive_anchor_link_rtc_user", msg);
            c20991416yT.LIZ.clear();
            for (Map.Entry<String, Object> entry : remoteViewMap.entrySet()) {
                c20991416yT.LIZ.add(new C20991716yW(entry.getKey(), entry.getValue(), true, 8184));
            }
            InterfaceC20991516yU interfaceC20991516yU2 = this.c;
            if (interfaceC20991516yU2 != null) {
                interfaceC20991516yU2.LJJLIIIIJ(this.r);
            }
            InterfaceC20991516yU interfaceC20991516yU3 = c20991916yY.LIZ;
            if (interfaceC20991516yU3 != null) {
                config = interfaceC20991516yU3.getConfig();
            } else {
                config = null;
            }
            this.s = (InterfaceC20944716qw) config;
            this.n = c20991916yY.LJ;
            if (c316830CNi.LIZ != null) {
                return;
            }
        }
        if (((Boolean) C0QEJ.LIZIZ.getValue(null, C0QEJ.LIZ[0])).booleanValue()) {
            ALogger.w("ttlive_pk", "AnchorRtcManager.setClient", new IllegalStateException());
        }
    }

    @Override // X.InterfaceC20923716nY
    public void LJJLJLI(String waterMarkId, C20993716yq regionArg, long j) {
        C170S c170s;
        InterfaceC20991516yU interfaceC20991516yU;
        Intrinsics.checkNotNullParameter(waterMarkId, "waterMarkId");
        Intrinsics.checkNotNullParameter(regionArg, "regionArg");
        Object obj = regionArg.LIZ;
        Object obj2 = null;
        if (obj instanceof InterfaceC406280Fpf) {
            if (!(obj instanceof C170S)) {
                obj = null;
            }
            c170s = (C170S) obj;
        } else {
            Object objLJ = ((InterfaceC20871816fB) C658270Pl8.LIZ(InterfaceC20871816fB.class)).getFactory().LJ(Reflection.getOrCreateKotlinClass(C170S.class), regionArg.LIZIZ);
            if (objLJ instanceof C170S) {
                obj2 = objLJ;
            }
            c170s = (C170S) obj2;
        }
        if (c170s != null && (interfaceC20991516yU = this.c) != null) {
            interfaceC20991516yU.LLJILJIL(waterMarkId, c170s, j);
        }
    }

    @Override // X.InterfaceC20923716nY
    public void LJLLLLLL(boolean z, String str, List<String> list) {
        List<String> list2;
        boolean z2 = false;
        if (z && str != null) {
            C20991716yW c20991716yWLJIIIIZZ = this.u.LJIIIIZZ(str);
            if (c20991716yWLJIIIIZZ != null) {
                this.u.LJII(str);
            }
            if (list == null || list.isEmpty()) {
                z2 = true;
            }
            if (!z2) {
                list2 = list;
            } else {
                list2 = null;
            }
            if (list2 != null) {
                for (String str2 : list2) {
                    StringBuilder sb = StringBuilderCache.get();
                    sb.append("remove invalidLinkIds: ");
                    sb.append(str2);
                    C21223317um.LIZJ(4, "AnchorRtcManager", StringBuilderCache.release(sb), null);
                    this.u.LJII(str2);
                }
            }
            C21223317um.LIZJ(4, "AnchorRtcManager", "doClear4StopWithLinkAudience remove " + c20991716yWLJIIIIZZ + ", invalid:" + list + ", " + this.u, null);
            return;
        }
        this.l = false;
        this.n = true;
    }

    @Override // X.InterfaceC20923716nY
    public void LLJJ(C20993716yq interactMode, int i, int i2) {
        C0P7B c0p7b;
        RtcAudioScene rtcAudioScene;
        Intrinsics.checkNotNullParameter(interactMode, "interactMode");
        Object obj = interactMode.LIZ;
        Object obj2 = null;
        if (obj instanceof InterfaceC406280Fpf) {
            if (!(obj instanceof C0P7B)) {
                obj = null;
            }
            c0p7b = (C0P7B) obj;
        } else {
            Object objLJ = ((InterfaceC20871816fB) C658270Pl8.LIZ(InterfaceC20871816fB.class)).getFactory().LJ(Reflection.getOrCreateKotlinClass(C0P7B.class), interactMode.LIZIZ);
            if (objLJ instanceof C0P7B) {
                obj2 = objLJ;
            }
            c0p7b = (C0P7B) obj2;
        }
        if (c0p7b == null) {
            return;
        }
        InterfaceC20991516yU interfaceC20991516yU = this.c;
        if (interfaceC20991516yU != null) {
            interfaceC20991516yU.LJLJJI(c0p7b);
        }
        InterfaceC20991516yU interfaceC20991516yU2 = this.c;
        if (interfaceC20991516yU2 != null) {
            C0P7B.LLLIZZ.getClass();
            if (Intrinsics.areEqual(c0p7b, C643790P6w.LIZJ)) {
                rtcAudioScene = RtcAudioScene.PK;
            } else {
                rtcAudioScene = RtcAudioScene.NORMAL;
            }
            interfaceC20991516yU2.LJIIJJI(rtcAudioScene.getValue());
        }
        InterfaceC20944716qw interfaceC20944716qw = this.s;
        if (interfaceC20944716qw != null) {
            interfaceC20944716qw.I5(i2);
        }
        C20991316yS c20991316yS = this.i;
        if (c20991316yS != null) {
            c20991316yS.LJII = i;
        }
    }

    @Override // X.InterfaceC20923716nY
    public void LLJJIJIL(String interactId, boolean z, String reason) {
        Intrinsics.checkNotNullParameter(interactId, "interactId");
        Intrinsics.checkNotNullParameter(reason, "reason");
        StringBuilder sb = StringBuilderCache.get();
        sb.append("muteRemoteVideo ");
        sb.append(interactId);
        sb.append(' ');
        sb.append(z);
        sb.append(", reason=");
        sb.append(reason);
        sb.append(" rtcOn=");
        sb.append(isEngineOn());
        ALogger.w("AnchorRtcManager", StringBuilderCache.release(sb));
        InterfaceC20991516yU interfaceC20991516yU = this.c;
        if (interfaceC20991516yU != null) {
            interfaceC20991516yU.LJJLIIIJJI(interactId, z);
        }
        C20991416yT c20991416yT = this.u;
        c20991416yT.getClass();
        C20991716yW c20991716yWLJIIIIZZ = c20991416yT.LJIIIIZZ(interactId);
        if (c20991716yWLJIIIIZZ != null) {
            c20991716yWLJIIIIZZ.LJI = z;
        }
    }

    @Override // X.InterfaceC20923716nY
    public void LJIIIZ(String interactId, boolean z, String reason) {
        Intrinsics.checkNotNullParameter(interactId, "interactId");
        Intrinsics.checkNotNullParameter(reason, "reason");
        StringBuilder sb = StringBuilderCache.get();
        sb.append("muteRemoteAudio ");
        sb.append(interactId);
        sb.append(' ');
        sb.append(z);
        sb.append(", reason=");
        sb.append(reason);
        sb.append(" rtcOn=");
        sb.append(isEngineOn());
        ALogger.w("AnchorRtcManager", StringBuilderCache.release(sb));
        InterfaceC20991516yU interfaceC20991516yU = this.c;
        if (interfaceC20991516yU != null) {
            interfaceC20991516yU.LJIIIZ(interactId, z, reason);
        }
        InterfaceC20991516yU interfaceC20991516yU2 = this.c;
        if (interfaceC20991516yU2 != null) {
            interfaceC20991516yU2.LIZLLL();
        }
        C20991416yT c20991416yT = this.u;
        c20991416yT.getClass();
        C20991716yW c20991716yWLJIIIIZZ = c20991416yT.LJIIIIZZ(interactId);
        if (c20991716yWLJIIIIZZ != null) {
            c20991716yWLJIIIIZZ.LJFF = z;
        }
        C20991716yW c20991716yWLJIIIIZZ2 = c20991416yT.LJIIIIZZ(interactId);
        if (c20991716yWLJIIIIZZ2 != null) {
            if (!z) {
                reason = "";
            }
            c20991716yWLJIIIIZZ2.LJIILIIL = reason;
        }
        C20991316yS c20991316yS = this.i;
        if (c20991316yS != null) {
            HashMap map = new HashMap();
            map.put("operation_biz_uid", interactId);
            map.put("res", 0);
            map.put("mute", Integer.valueOf(z ? 1 : 0));
            c20991316yS.LJI.LJIJ(LiveTracingMonitorKt.EventModule.PK, "mute_remote_audio_stream_with_struid", map, false);
        }
        if (z) {
            this.f4346t.add(interactId);
        } else {
            this.f4346t.remove(interactId);
        }
    }

    @Override // X.InterfaceC20923716nY
    public void LJLJI(String uid, int i, String reason) {
        InterfaceC20993416yn rtcEngine;
        boolean z;
        Intrinsics.checkNotNullParameter(uid, "uid");
        Intrinsics.checkNotNullParameter(reason, "reason");
        InterfaceC20991516yU interfaceC20991516yU = this.c;
        if (interfaceC20991516yU == null) {
            return;
        }
        StringBuilder sb = StringBuilderCache.get();
        sb.append("setRemoteAudioPlaybackVolume ");
        sb.append(uid);
        sb.append(' ');
        sb.append(i);
        sb.append(' ');
        sb.append(reason);
        ALogger.w("AnchorRtcManager", StringBuilderCache.release(sb));
        C20991316yS c20991316yS = this.i;
        c20991316yS.getClass();
        HashMap<String, Object> mapLIZJ = c20991316yS.LIZJ();
        mapLIZJ.put("uid", uid);
        mapLIZJ.put("volume", String.valueOf(i));
        mapLIZJ.put(MiPushCommandMessage.KEY_REASON, reason);
        c20991316yS.LJI.LJIJ(c20991316yS.LIZLLL(), "setRemoteAudioPlaybackVolume", mapLIZJ, false);
        C20991616yV c20991616yV = C20991616yV.LIZ;
        c20991616yV.getClass();
        if (((Boolean) C20991616yV.LJIIJ.getValue(c20991616yV, C20991616yV.LIZIZ[8])).booleanValue()) {
            InterfaceC20991516yU interfaceC20991516yU2 = this.c;
            if (interfaceC20991516yU2 != null) {
                interfaceC20991516yU2.LJLJI(uid, i, reason);
            }
        } else {
            InterfaceC20991516yU interfaceC20991516yU3 = this.c;
            if (interfaceC20991516yU3 != null && (rtcEngine = interfaceC20991516yU3.getRtcEngine()) != null) {
                rtcEngine.LIZJ(i, interfaceC20991516yU.getRtcRoomId(), uid);
            }
        }
        C20991416yT c20991416yT = this.u;
        if (i == 0) {
            z = true;
        } else {
            z = false;
        }
        c20991416yT.getClass();
        C20991716yW c20991716yWLJIIIIZZ = c20991416yT.LJIIIIZZ(uid);
        if (c20991716yWLJIIIIZZ != null) {
            c20991716yWLJIIIIZZ.LJIIIIZZ = z;
        }
    }

    @Override // X.InterfaceC20923716nY
    public void LLJJJ(String interactId, boolean z, String reason) {
        InterfaceC20993416yn rtcEngine;
        Intrinsics.checkNotNullParameter(interactId, "interactId");
        Intrinsics.checkNotNullParameter(reason, "reason");
        InterfaceC20991516yU interfaceC20991516yU = this.c;
        if (interfaceC20991516yU == null) {
            return;
        }
        C20991316yS c20991316yS = this.i;
        c20991316yS.getClass();
        HashMap<String, Object> mapLIZJ = c20991316yS.LIZJ();
        mapLIZJ.put("mute", String.valueOf(z));
        mapLIZJ.put("interactId", interactId);
        mapLIZJ.put(MiPushCommandMessage.KEY_REASON, reason);
        c20991316yS.LJI.LJIJ(c20991316yS.LIZLLL(), "muteRemoteAudioPlayVolume", mapLIZJ, false);
        StringBuilder sb = StringBuilderCache.get();
        sb.append("muteRemoteAudioPlayVolume ");
        sb.append(interactId);
        sb.append(' ');
        sb.append(z);
        ALogger.w("AnchorRtcManager", StringBuilderCache.release(sb));
        C20991616yV c20991616yV = C20991616yV.LIZ;
        c20991616yV.getClass();
        boolean zBooleanValue = ((Boolean) C20991616yV.LJIIJ.getValue(c20991616yV, C20991616yV.LIZIZ[8])).booleanValue();
        int i = 0;
        if (zBooleanValue) {
            InterfaceC20991516yU interfaceC20991516yU2 = this.c;
            if (interfaceC20991516yU2 != null) {
                if (!z) {
                    i = 100;
                }
                interfaceC20991516yU2.LJLJI(interactId, i, reason);
            }
        } else {
            InterfaceC20991516yU interfaceC20991516yU3 = this.c;
            if (interfaceC20991516yU3 != null && (rtcEngine = interfaceC20991516yU3.getRtcEngine()) != null) {
                String rtcRoomId = interfaceC20991516yU.getRtcRoomId();
                if (!z) {
                    i = 100;
                }
                rtcEngine.LIZJ(i, rtcRoomId, interactId);
            }
        }
        C20991416yT c20991416yT = this.u;
        c20991416yT.getClass();
        C20991716yW c20991716yWLJIIIIZZ = c20991416yT.LJIIIIZZ(interactId);
        if (c20991716yWLJIIIIZZ != null) {
            c20991716yWLJIIIIZZ.LJIIJJI = z;
        }
    }

    @Override // X.InterfaceC20923716nY
    public void LLJJLIIIJLLLLLLLZ(String str, String src, Map<String, ? extends Object> map) {
        C20991316yS c20991316yS;
        Intrinsics.checkNotNullParameter(src, "src");
        if (((Boolean) C0QEJ.LJ.getValue(null, C0QEJ.LIZ[3])).booleanValue() && (c20991316yS = this.i) != null && !TextUtils.isEmpty(str)) {
            HashMap<String, Object> mapLIZJ = c20991316yS.LIZJ();
            String str2 = "";
            if (str != null) {
                str2 = str;
            }
            mapLIZJ.put("livecore_params", str2);
            mapLIZJ.put("update_src", src);
            try {
                JSONObject jSONObjectOptJSONObject = new JSONObject(str).optJSONObject("PushBase");
                if (jSONObjectOptJSONObject != null) {
                    int iOptInt = jSONObjectOptJSONObject.optInt("cap_adapted_width");
                    int iOptInt2 = jSONObjectOptJSONObject.optInt("cap_adapted_height");
                    int iOptInt3 = jSONObjectOptJSONObject.optInt("videoCaptureWidth");
                    int iOptInt4 = jSONObjectOptJSONObject.optInt("videoCaptureHeight");
                    mapLIZJ.put("cap_adapted_width", Integer.valueOf(iOptInt));
                    mapLIZJ.put("cap_adapted_height", Integer.valueOf(iOptInt2));
                    mapLIZJ.put("video_capture_width", Integer.valueOf(iOptInt3));
                    mapLIZJ.put("video_capture_height", Integer.valueOf(iOptInt4));
                    StringBuilder sb = StringBuilderCache.get();
                    sb.append(iOptInt);
                    sb.append('*');
                    sb.append(iOptInt2);
                    mapLIZJ.put("ext_livecore_resolution", StringBuilderCache.release(sb));
                    StringBuilder sb2 = StringBuilderCache.get();
                    sb2.append(iOptInt3);
                    sb2.append('*');
                    sb2.append(iOptInt4);
                    mapLIZJ.put("ext_capture_resolution", StringBuilderCache.release(sb2));
                    if (map != null) {
                        mapLIZJ.putAll(map);
                    }
                    c20991316yS.LJI.LJIJ(c20991316yS.LIZLLL(), "switch_rtc_and_livecore_ext_info", mapLIZJ, true);
                }
            } catch (JSONException e) {
                CatcherTrace.reportThrowable(e, "c.b.a.l.rev4.rt.anc118", "monitorLiveCoreCaptResolution", "org/json/JSONException", ProfileManager.VERSION);
                StringBuilder sb3 = StringBuilderCache.get();
                sb3.append("e = ");
                sb3.append(e);
                ALogger.i("monitorLiveCoreCaptResolution", StringBuilderCache.release(sb3));
            }
        }
    }

    @Override // X.InterfaceC20923716nY
    public Integer LJJJ(Map<Long, String> rtcInfoMap, String reqFrom, String channelId) {
        String string;
        long[] longArray;
        Intrinsics.checkNotNullParameter(rtcInfoMap, "rtcInfoMap");
        Intrinsics.checkNotNullParameter(reqFrom, "reqFrom");
        Intrinsics.checkNotNullParameter(channelId, "channelId");
        ArrayList arrayList = new ArrayList();
        Iterator<Map.Entry<Long, String>> it = rtcInfoMap.entrySet().iterator();
        while (true) {
            Object obj = null;
            if (!it.hasNext()) {
                break;
            }
            Map.Entry<Long, String> next = it.next();
            if (next.getKey().longValue() != this.b.getId()) {
                Object objLIZJ = ((InterfaceC20871816fB) C658270Pl8.LIZ(InterfaceC20871816fB.class)).getFactory().LIZJ(Reflection.getOrCreateKotlinClass(C0PA4.class), new C0P6W(String.valueOf(next.getKey().longValue()), next.getValue()));
                if (objLIZJ instanceof C0PA4) {
                    obj = objLIZJ;
                }
                if (obj != null) {
                    arrayList.add(obj);
                }
            }
        }
        this.v.clear();
        this.v.addAll(arrayList);
        StringBuilder sb = new StringBuilder("updateForwardStreamToRooms channelId = ");
        sb.append(channelId);
        sb.append(" keys:");
        sb.append(rtcInfoMap.keySet());
        sb.append(" forwardRooms=");
        ArrayList<C0PA4> arrayList2 = this.v;
        ArrayList arrayList3 = new ArrayList(CollectionsKt__IterablesKt.collectionSizeOrDefault(arrayList2, 10));
        Iterator<C0PA4> it2 = arrayList2.iterator();
        while (it2.hasNext()) {
            arrayList3.add(it2.next().getRoomId());
        }
        sb.append(arrayList3);
        sb.append(" from:");
        sb.append(reqFrom);
        ALogger.e("AnchorRtcManager", sb.toString());
        C20991316yS c20991316yS = this.i;
        c20991316yS.getClass();
        Set<Long> setKeySet = rtcInfoMap.keySet();
        if (setKeySet != null && (longArray = CollectionsKt___CollectionsKt.toLongArray(setKeySet)) != null) {
            string = Arrays.toString(longArray);
            Intrinsics.checkNotNullExpressionValue(string, "toString(...)");
        } else {
            string = null;
        }
        HashMap<String, Object> mapLIZJ = c20991316yS.LIZJ();
        Intrinsics.checkNotNull(string);
        mapLIZJ.put("rtc_map_keys", string);
        ArrayList arrayList4 = new ArrayList(CollectionsKt__IterablesKt.collectionSizeOrDefault(arrayList, 10));
        Iterator it3 = arrayList.iterator();
        while (it3.hasNext()) {
            arrayList4.add(((C0PA4) it3.next()).getRoomId());
        }
        mapLIZJ.put("forward_rooms", arrayList4.toString());
        mapLIZJ.put("req_from", reqFrom);
        c20991316yS.LJI.LJIJ(c20991316yS.LIZLLL(), "update_forward_stream", mapLIZJ, false);
        StringBuilder sb2 = StringBuilderCache.get();
        sb2.append("updateForward_");
        sb2.append(reqFrom);
        c20991316yS.LIZIZ(StringBuilderCache.release(sb2), arrayList);
        InterfaceC20991516yU interfaceC20991516yU = this.c;
        if (interfaceC20991516yU == null) {
            return null;
        }
        return Integer.valueOf(interfaceC20991516yU.LLJLIL(this.v, channelId));
    }

    /* JADX WARN: Multi-variable type inference failed */
    @Override // X.InterfaceC20923716nY
    public Integer LLILLIZIL(Map<Long, String> rtcInfoMap, String reqFrom, String channelId) {
        String string;
        long[] longArray;
        Intrinsics.checkNotNullParameter(rtcInfoMap, "rtcInfoMap");
        Intrinsics.checkNotNullParameter(reqFrom, "reqFrom");
        Intrinsics.checkNotNullParameter(channelId, "channelId");
        ArrayList<C0PA4> arrayList = new ArrayList<>();
        Iterator<Map.Entry<Long, String>> it = rtcInfoMap.entrySet().iterator();
        while (true) {
            C0PA4 c0pa4 = null;
            if (!it.hasNext()) {
                break;
            }
            Map.Entry<Long, String> next = it.next();
            if (next.getKey().longValue() != this.b.getId()) {
                Object objLIZJ = ((InterfaceC20871816fB) C658270Pl8.LIZ(InterfaceC20871816fB.class)).getFactory().LIZJ(Reflection.getOrCreateKotlinClass(C0PA4.class), new C0P6W(String.valueOf(next.getKey().longValue()), next.getValue()));
                if (objLIZJ instanceof C0PA4) {
                    c0pa4 = objLIZJ;
                }
                if (c0pa4 != null) {
                    arrayList.add(c0pa4);
                }
            }
        }
        this.v.clear();
        this.v.addAll(arrayList);
        this.o = true;
        StringBuilder sb = new StringBuilder("startForwardStreamToRooms channelId = ");
        sb.append(channelId);
        sb.append(' ');
        sb.append(rtcInfoMap.keySet());
        sb.append(" forwardRooms=");
        ArrayList<C0PA4> arrayList2 = this.v;
        ArrayList arrayList3 = new ArrayList(CollectionsKt__IterablesKt.collectionSizeOrDefault(arrayList2, 10));
        Iterator<C0PA4> it2 = arrayList2.iterator();
        while (it2.hasNext()) {
            arrayList3.add(it2.next().getRoomId());
        }
        sb.append(arrayList3);
        sb.append(" from:");
        sb.append(reqFrom);
        ALogger.e("AnchorRtcManager", sb.toString());
        C20991316yS c20991316yS = this.i;
        c20991316yS.getClass();
        Set<Long> setKeySet = rtcInfoMap.keySet();
        if (setKeySet != null && (longArray = CollectionsKt___CollectionsKt.toLongArray(setKeySet)) != null) {
            string = Arrays.toString(longArray);
            Intrinsics.checkNotNullExpressionValue(string, "toString(...)");
        } else {
            string = null;
        }
        HashMap<String, Object> mapLIZJ = c20991316yS.LIZJ();
        Intrinsics.checkNotNull(string);
        mapLIZJ.put("rtc_map_keys", string);
        ArrayList arrayList4 = new ArrayList(CollectionsKt__IterablesKt.collectionSizeOrDefault(arrayList, 10));
        Iterator<C0PA4> it3 = arrayList.iterator();
        while (it3.hasNext()) {
            arrayList4.add(it3.next().getRoomId());
        }
        mapLIZJ.put("forward_rooms", arrayList4.toString());
        mapLIZJ.put("req_from", reqFrom);
        c20991316yS.LJI.LJIJ(c20991316yS.LIZLLL(), "start_forward_stream", mapLIZJ, false);
        StringBuilder sb2 = StringBuilderCache.get();
        sb2.append("startForward_");
        sb2.append(reqFrom);
        c20991316yS.LIZIZ(StringBuilderCache.release(sb2), arrayList);
        InterfaceC20991516yU interfaceC20991516yU = this.c;
        if (interfaceC20991516yU == null) {
            return null;
        }
        return Integer.valueOf(interfaceC20991516yU.LLD(arrayList, channelId));
    }

    /* JADX WARN: Multi-variable type inference failed */
    public final InterfaceC20991516yU LLLIILIL(InterfaceC20938716py interfaceC20938716py, InterfaceC20948916rc interfaceC20948916rc, String str) throws JSONException {
        C0P69 c0p69;
        String string;
        MutableLiveData mutableLiveDataCg;
        AbstractC20956016sl abstractC20956016sl;
        Map<String, String> anchorAbMap;
        Iterator<String> itKeys;
        Object obj = null;
        Object objLIZJ = ((InterfaceC20871816fB) C658270Pl8.LIZ(InterfaceC20871816fB.class)).getFactory().LIZJ(Reflection.getOrCreateKotlinClass(InterfaceC20944716qw.class), null);
        if (!(objLIZJ instanceof InterfaceC20944716qw)) {
            objLIZJ = null;
        }
        InterfaceC20944716qw interfaceC20944716qw = (InterfaceC20944716qw) objLIZJ;
        if (interfaceC20944716qw == null) {
            return null;
        }
        interfaceC20944716qw.setContext(((InterfaceC20992016yZ) C658270Pl8.LIZ(InterfaceC20992016yZ.class)).getHostContext());
        interfaceC20944716qw.setRtcExtInfo(str);
        interfaceC20944716qw.o6(5);
        interfaceC20944716qw.setProjectKey(((InterfaceC1650980sxJ) C658270Pl8.LIZ(InterfaceC1650980sxJ.class)).G5());
        interfaceC20944716qw.b6(((InterfaceC20992016yZ) C658270Pl8.LIZ(InterfaceC20992016yZ.class)).getChannel());
        interfaceC20944716qw.setAppId(String.valueOf(((InterfaceC20992016yZ) C658270Pl8.LIZ(InterfaceC20992016yZ.class)).getAppId()));
        interfaceC20944716qw.setAppVersion(((InterfaceC20992016yZ) C658270Pl8.LIZ(InterfaceC20992016yZ.class)).getVersionCode());
        interfaceC20944716qw.f6(String.valueOf(((InterfaceC20992016yZ) C658270Pl8.LIZ(InterfaceC20992016yZ.class)).getUpdateVersionCode()));
        C20991616yV c20991616yV = C20991616yV.LIZ;
        c20991616yV.getClass();
        interfaceC20944716qw.S5(((Boolean) C20991616yV.LJIIIIZZ.getValue(c20991616yV, C20991616yV.LIZIZ[6])).booleanValue());
        if (((InterfaceC20992016yZ) C658270Pl8.LIZ(InterfaceC20992016yZ.class)).isBoe()) {
            C0P7F.I3.getClass();
            interfaceC20944716qw.h6(C643820P6z.LIZIZ);
        }
        if (((Boolean) C0QEJ.LJIIJ.getValue(null, C0QEJ.LIZ[9])).booleanValue()) {
            interfaceC20944716qw.M5(1);
        }
        C0CO5.LIZ.getValue().booleanValue();
        IRoom room = this.b;
        Intrinsics.checkNotNullParameter(room, "room");
        JSONObject jSONObject = new JSONObject();
        JSONObject jSONObjectLIZIZ = C937180aO1.LIZIZ();
        int i = 2;
        if (jSONObjectLIZIZ != null && (itKeys = jSONObjectLIZIZ.keys()) != null) {
            while (itKeys.hasNext()) {
                String next = itKeys.next();
                if (next != null && StringsKt__StringsJVMKt.startsWith$default(next, "rtc_ab", false, 2, null)) {
                    jSONObject.put(next, C937180aO1.LIZLLL(next));
                }
            }
        }
        IMainRoomLinkExt iMainRoomLinkExt = (IMainRoomLinkExt) ((IRoomLinkExt) room.castTo(IRoomLinkExt.class)).castToOrNull(IMainRoomLinkExt.class);
        if (iMainRoomLinkExt != null && (anchorAbMap = iMainRoomLinkExt.getAnchorAbMap()) != null) {
            for (String str2 : anchorAbMap.keySet()) {
                if (StringsKt__StringsJVMKt.startsWith$default(str2, "rtc_anchor_ab", false, i, obj)) {
                    try {
                        jSONObject.put(str2, new JSONObject(anchorAbMap.get(str2)));
                    } catch (JSONException e) {
                        CatcherTrace.reportThrowable(e, "c.b.a.l.rev4.rt.rtc16", "grtabd", "org/json/JSONException", ProfileManager.VERSION);
                        ALogger.e("rtc_ab", e);
                    }
                }
                obj = null;
                i = 2;
            }
        }
        String strCom_ss_android_ugc_aweme_lancet_MemoryOptLancet_toString = GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_MemoryOptLancet_toString(jSONObject);
        Intrinsics.checkNotNullExpressionValue(strCom_ss_android_ugc_aweme_lancet_MemoryOptLancet_toString, "toString(...)");
        interfaceC20944716qw.R5(strCom_ss_android_ugc_aweme_lancet_MemoryOptLancet_toString);
        C0P7C.LLLJ.getClass();
        C0P7C c0p7c = C643810P6y.LIZIZ;
        interfaceC20944716qw.T5(c0p7c);
        C20991616yV c20991616yV2 = C20991616yV.LIZ;
        c20991616yV2.getClass();
        ReadOnlyProperty readOnlyProperty = C20991616yV.LIZJ;
        KProperty<?>[] kPropertyArr = C20991616yV.LIZIZ;
        if (((Number) readOnlyProperty.getValue(c20991616yV2, kPropertyArr[0])).intValue() >= 0) {
            int iIntValue = ((Number) readOnlyProperty.getValue(c20991616yV2, kPropertyArr[0])).intValue();
            interfaceC20944716qw.X5(false);
            if (iIntValue != 0) {
                if (iIntValue != 1) {
                    c0p7c = C643810P6y.LIZLLL;
                } else {
                    c0p7c = C643810P6y.LIZJ;
                }
            }
            interfaceC20944716qw.T5(c0p7c);
        }
        if (C0P69.class.isAssignableFrom(interfaceC20944716qw.getClass()) && (c0p69 = (C0P69) interfaceC20944716qw) != null) {
            InterfaceC20920216mz interfaceC20920216mzLIZ = C20936616pd.LIZ();
            if (interfaceC20920216mzLIZ != null && (mutableLiveDataCg = interfaceC20920216mzLIZ.Cg()) != null && (abstractC20956016sl = (AbstractC20956016sl) mutableLiveDataCg.getValue()) != null) {
                string = Long.valueOf(abstractC20956016sl.LIZ).toString();
            } else {
                string = null;
            }
            c0p69.LJJIJIL(string);
        }
        if (interfaceC20948916rc != null) {
            interfaceC20948916rc.LIZ(new C20993716yq(interfaceC20944716qw));
        }
        this.s = interfaceC20944716qw;
        if (str == null || str.length() == 0) {
            ALogger.e("AnchorRtcManager", "dataHolder.rtcInfo is empty");
        }
        if (interfaceC20938716py != null) {
            return interfaceC20938716py.LLJ(interfaceC20944716qw);
        }
        return null;
    }

    @Override // X.C0P70
    public void LIZIZ(InterfaceC20991516yU interfaceC20991516yU, int i, long j, Exception exc) {
        this.h.post(new ARunnableS2S0201100_43(i, j, this, exc, 1));
    }

    @Override // X.C0P70
    public void LJI(InterfaceC20991516yU interfaceC20991516yU, int i, long j, Object... params) {
        Intrinsics.checkNotNullParameter(params, "params");
        this.h.post(new ARunnableS2S0201100_43(i, j, this, params, 0));
    }

    public static void LLLILZJ(int i, C20991216yR c20991216yR, long j, Exception exc) {
        InterfaceC20991516yU.LLLILZJ.getClass();
        String message = null;
        if (i == -1) {
            C20991316yS c20991316yS = c20991216yR.i;
            if (c20991316yS != null) {
                if (exc != null) {
                    message = exc.getMessage();
                }
                C20949616rj c20949616rj = c20991316yS.LJI;
                LiveTracingMonitorKt.EventModule eventModuleLIZLLL = c20991316yS.LIZLLL();
                int i2 = (int) j;
                if (message == null) {
                    message = "";
                }
                c20949616rj.LJIJJLI(eventModuleLIZLLL, "start_error", "", c20991316yS.LIZJ(), i2, message);
            }
            Disposable disposable = c20991216yR.g;
            if (disposable != null) {
                disposable.dispose();
            }
            Iterator<InterfaceC20991816yX> it = c20991216yR.f.iterator();
            Intrinsics.checkNotNullExpressionValue(it, "iterator(...)");
            while (it.hasNext()) {
                InterfaceC20991816yX next = it.next();
                if (next != null) {
                    next.LJII(j, exc);
                }
            }
            return;
        }
        if (i == -2) {
            C20991316yS c20991316yS2 = c20991216yR.i;
            if (c20991316yS2 != null) {
                if (exc != null) {
                    message = exc.getMessage();
                }
                c20991316yS2.LJII(j, message);
                return;
            }
            return;
        }
        if (i == -4) {
            C20991316yS c20991316yS3 = c20991216yR.i;
            if (c20991316yS3 == null) {
                return;
            }
            if (exc != null) {
                message = exc.getMessage();
            }
            c20991316yS3.LJII(j, message);
            return;
        }
        if (i != -3) {
            return;
        }
        C20991316yS c20991316yS4 = c20991216yR.i;
        if (c20991316yS4 != null) {
            if (exc != null) {
                message = exc.getMessage();
            }
            c20991316yS4.LJII(j, message);
        }
        Iterator<InterfaceC20991816yX> it2 = c20991216yR.f.iterator();
        Intrinsics.checkNotNullExpressionValue(it2, "iterator(...)");
        while (it2.hasNext()) {
            InterfaceC20991816yX next2 = it2.next();
            if (next2 != null) {
                next2.LJJI(j, exc);
            }
        }
    }

    @Override // X.InterfaceC20923716nY
    public void LJIL(String str, String src, int i, int i2, Map<String, ? extends Object> map) {
        int width;
        InterfaceC631110OiQ interfaceC631110OiQLJLJJLL;
        C629610Og0 localOriginLayer;
        InterfaceC631110OiQ interfaceC631110OiQLJLJJLL2;
        C629610Og0 localOriginLayer2;
        Intrinsics.checkNotNullParameter(src, "src");
        if (!((Boolean) C0QEJ.LJFF.getValue(null, C0QEJ.LIZ[4])).booleanValue()) {
            return;
        }
        IConfig config = getConfig();
        int height = 0;
        if (config != null && !config.LJIILIIL()) {
            C20991316yS c20991316yS = this.i;
            if (c20991316yS != null) {
                c20991316yS.LJ(str, src, i, i2, map, this.u);
                return;
            }
            return;
        }
        C20991316yS c20991316yS2 = this.i;
        if (c20991316yS2 == null) {
            return;
        }
        InterfaceC20989816yD interfaceC20989816yDLLLII = LLLII();
        if (interfaceC20989816yDLLLII != null && (interfaceC631110OiQLJLJJLL2 = interfaceC20989816yDLLLII.LJLJJLL()) != null && (localOriginLayer2 = interfaceC631110OiQLJLJJLL2.getLocalOriginLayer()) != null) {
            width = localOriginLayer2.getWidth();
        } else {
            width = 0;
        }
        InterfaceC20989816yD interfaceC20989816yDLLLII2 = LLLII();
        if (interfaceC20989816yDLLLII2 != null && (interfaceC631110OiQLJLJJLL = interfaceC20989816yDLLLII2.LJLJJLL()) != null && (localOriginLayer = interfaceC631110OiQLJLJJLL.getLocalOriginLayer()) != null) {
            height = localOriginLayer.getHeight();
        }
        c20991316yS2.LJ(str, src, width, height, map, this.u);
    }

    /* JADX WARN: Multi-variable type inference failed */
    @Override // X.InterfaceC20923716nY
    public void LLJJIII(C20993716yq c20993716yq, InterfaceC20948916rc configInvocation, String rtcExtInfo, int i, C20933316p6 params) throws JSONException {
        InterfaceC20938716py interfaceC20938716py;
        Long lValueOf;
        InterfaceC20993116yk liveStream;
        InterfaceC20991516yU interfaceC20991516yU;
        IMultiChannelInfoBridge iMultiChannelInfoBridge;
        IMultiChannelInfo iMultiChannelInfo;
        Map<Long, String> channelMap;
        String string;
        MutableLiveData mutableLiveDataCg;
        AbstractC20956016sl abstractC20956016sl;
        InterfaceC20989816yD liveCore;
        C0P7B c0p7bP5;
        RtcAudioScene rtcAudioScene;
        InterfaceC20989816yD liveCore2;
        MutableLiveData mutableLiveDataCg2;
        AbstractC20956016sl abstractC20956016sl2;
        Intrinsics.checkNotNullParameter(configInvocation, "configInvocation");
        Intrinsics.checkNotNullParameter(rtcExtInfo, "rtcExtInfo");
        Intrinsics.checkNotNullParameter(params, "params");
        if (c20993716yq != null) {
            Object obj = c20993716yq.LIZ;
            if (obj instanceof InterfaceC406280Fpf) {
                if (!(obj instanceof InterfaceC20938716py)) {
                    obj = null;
                }
                interfaceC20938716py = (InterfaceC20938716py) obj;
            } else {
                Object objLJ = ((InterfaceC20871816fB) C658270Pl8.LIZ(InterfaceC20871816fB.class)).getFactory().LJ(Reflection.getOrCreateKotlinClass(InterfaceC20938716py.class), c20993716yq.LIZIZ);
                if (!(objLJ instanceof InterfaceC20938716py)) {
                    objLJ = null;
                }
                interfaceC20938716py = (InterfaceC20938716py) objLJ;
            }
        } else {
            interfaceC20938716py = null;
        }
        if (isEngineOn()) {
            C20991316yS c20991316yS = this.i;
            if (c20991316yS != null) {
                C20936616pd.LJFF().LJFF(c20991316yS.LIZLLL(), "double_start", new JSONObject());
            }
            ALogger.e("AnchorRtcManager", "rtc already start.");
            return;
        }
        if (TextUtils.isEmpty(rtcExtInfo)) {
            C20991316yS c20991316yS2 = this.i;
            if (c20991316yS2 != null) {
                c20991316yS2.LJFF("startEngine");
            }
            Iterator<InterfaceC20991816yX> it = this.f.iterator();
            Intrinsics.checkNotNullExpressionValue(it, "iterator(...)");
            while (it.hasNext()) {
                InterfaceC20991816yX next = it.next();
                if (next != null) {
                    next.LJII(-1L, new IllegalStateException("rtc_ext_info is empty"));
                }
            }
            return;
        }
        this.x = rtcExtInfo;
        this.j = false;
        this.f4345m = false;
        this.u.LIZIZ("startRtc");
        Disposable disposable = this.g;
        if (disposable != null) {
            disposable.dispose();
        }
        ReadOnlyProperty readOnlyProperty = C0QEJ.LIZJ;
        KProperty<?>[] kPropertyArr = C0QEJ.LIZ;
        if (((Boolean) readOnlyProperty.getValue(null, kPropertyArr[1])).booleanValue()) {
            Observable<Long> observableTimer = Observable.timer(15L, TimeUnit.SECONDS);
            C1637570sbg c1637570sbg = RxUtil.LIZ;
            this.g = observableTimer.compose(new C945080aal()).subscribe(new AConsumerS130S0100000_43((Object) new AObjectS332S0100000_43(this, 158), 345));
        }
        this.q = System.currentTimeMillis();
        StringBuilder sb = StringBuilderCache.get();
        sb.append(this.b.getRoomId());
        sb.append('_');
        InterfaceC20920216mz interfaceC20920216mzLIZ = C20936616pd.LIZ();
        if (interfaceC20920216mzLIZ != null && (mutableLiveDataCg2 = interfaceC20920216mzLIZ.Cg()) != null && (abstractC20956016sl2 = (AbstractC20956016sl) mutableLiveDataCg2.getValue()) != null) {
            lValueOf = Long.valueOf(abstractC20956016sl2.LIZ);
        } else {
            lValueOf = null;
        }
        sb.append(lValueOf);
        sb.append('_');
        sb.append(this.q);
        this.A = StringBuilderCache.release(sb);
        if (interfaceC20938716py == null) {
            liveStream = null;
        } else {
            try {
                liveStream = interfaceC20938716py.getLiveStream();
            } catch (Exception e) {
                CatcherTrace.reportThrowable(e, "c.b.a.l.rev4.rt.anc20", "steng", "java/lang/Exception", ProfileManager.VERSION);
                Disposable disposable2 = this.g;
                if (disposable2 != null) {
                    disposable2.dispose();
                }
                C20991316yS c20991316yS3 = this.i;
                if (c20991316yS3 != null) {
                    JSONObject jSONObject = new JSONObject();
                    jSONObject.put("message", e.getMessage());
                    e.printStackTrace(new PrintWriter(new StringWriter()));
                    jSONObject.put("trace", e.toString());
                    C20936616pd.LJFF().LJFF(c20991316yS3.LIZLLL(), "start_error", jSONObject);
                }
                Iterator<InterfaceC20991816yX> it2 = this.f.iterator();
                Intrinsics.checkNotNullExpressionValue(it2, "iterator(...)");
                while (it2.hasNext()) {
                    InterfaceC20991816yX next2 = it2.next();
                    if (next2 != null) {
                        next2.LJII(10002L, e);
                    }
                }
                return;
            }
        }
        this.d = liveStream;
        C20991616yV c20991616yV = C20991616yV.LIZ;
        c20991616yV.getClass();
        ReadOnlyProperty readOnlyProperty2 = C20991616yV.LJII;
        KProperty<?>[] kPropertyArr2 = C20991616yV.LIZIZ;
        if (((Boolean) readOnlyProperty2.getValue(c20991616yV, kPropertyArr2[5])).booleanValue() && interfaceC20938716py != null && (liveCore2 = interfaceC20938716py.getLiveCore()) != null) {
            this.e = liveCore2;
        }
        InterfaceC20991516yU interfaceC20991516yULLLIILIL = LLLIILIL(interfaceC20938716py, configInvocation, rtcExtInfo);
        this.c = interfaceC20991516yULLLIILIL;
        if (interfaceC20991516yULLLIILIL != null) {
            interfaceC20991516yULLLIILIL.LJJLIIIIJ(this.r);
        }
        boolean z = params.LIZIZ;
        if (!z) {
            LJLI(z);
        }
        InterfaceC20991516yU interfaceC20991516yU2 = this.c;
        if (interfaceC20991516yU2 != null) {
            InterfaceC20944716qw interfaceC20944716qw = this.s;
            if (interfaceC20944716qw != null) {
                c0p7bP5 = interfaceC20944716qw.P5();
            } else {
                c0p7bP5 = null;
            }
            C0P7B.LLLIZZ.getClass();
            if (Intrinsics.areEqual(c0p7bP5, C643790P6w.LIZJ)) {
                rtcAudioScene = RtcAudioScene.PK;
            } else {
                rtcAudioScene = RtcAudioScene.NORMAL;
            }
            interfaceC20991516yU2.LJIIJJI(rtcAudioScene.getValue());
        }
        InterfaceC20993816yr interfaceC20993816yr = (InterfaceC20993816yr) this.B.getValue();
        if (interfaceC20993816yr != null) {
            if (interfaceC20938716py == null) {
                liveCore = null;
            } else {
                liveCore = interfaceC20938716py.getLiveCore();
            }
            interfaceC20993816yr.LIZ(liveCore);
        }
        InterfaceC20944716qw interfaceC20944716qw2 = this.s;
        if (interfaceC20944716qw2 != null) {
            interfaceC20944716qw2.setLinkerSessionId(this.A);
        }
        if (params.LIZ) {
            InterfaceC20991516yU interfaceC20991516yU3 = this.c;
            if (interfaceC20991516yU3 != null) {
                interfaceC20991516yU3.start();
            }
            this.j = true;
        } else {
            InterfaceC20991516yU interfaceC20991516yU4 = this.c;
            if (interfaceC20991516yU4 != null) {
                interfaceC20991516yU4.LJJLIIIJILLIZJL();
            }
        }
        if (((Boolean) C0QEJ.LIZLLL.getValue(null, kPropertyArr[2])).booleanValue() && params.LIZJ && (iMultiChannelInfoBridge = params.LIZLLL) != null && (iMultiChannelInfo = (IMultiChannelInfo) iMultiChannelInfoBridge.castTo(IMultiChannelInfo.class)) != null && iMultiChannelInfo.getUseMultiChannel() && (channelMap = iMultiChannelInfo.getChannelMap()) != null) {
            InterfaceC20920216mz interfaceC20920216mzLIZ2 = C20936616pd.LIZ();
            if (interfaceC20920216mzLIZ2 == null || (mutableLiveDataCg = interfaceC20920216mzLIZ2.Cg()) == null || (abstractC20956016sl = (AbstractC20956016sl) mutableLiveDataCg.getValue()) == null || (string = Long.valueOf(abstractC20956016sl.LIZ).toString()) == null) {
                string = "";
            }
            LLILLIZIL(channelMap, "start", string);
        }
        this.i.LJIILL(params, rtcExtInfo);
        InterfaceC20991516yU interfaceC20991516yU5 = this.c;
        if (interfaceC20991516yU5 != null) {
            interfaceC20991516yU5.LJJLIIJ();
        }
        this.l = true;
        if (((Boolean) C20991616yV.LJ.getValue(c20991616yV, kPropertyArr2[2])).booleanValue() && (interfaceC20991516yU = this.c) != null) {
            interfaceC20991516yU.LLII(true);
        }
    }
}

package X;

import Y.AConsumerS112S0100000_25;
import androidx.lifecycle.LifecycleOwner;
import com.bytedance.ies.ugc.appcontext.AppMonitor;
import com.bytedance.memoryx.StringBuilderCache;
import com.ss.android.agilelogger.ALog;
import com.ss.android.ugc.aweme.campaign_impl.event.PlayerTimeLiveData$startRecord$1;
import com.ss.android.ugc.aweme.campaign_impl.event.PlayerTimeLiveData$startRecord$3;
import com.ss.android.ugc.aweme.compat.nullable.Observer;
import com.ss.android.ugc.campaign.log.CampaignLogger;
import io.reactivex.Observable;
import io.reactivex.disposables.Disposable;
import io.reactivex.functions.Predicate;
import io.reactivex.schedulers.Schedulers;
import java.util.concurrent.ConcurrentHashMap;
import java.util.concurrent.TimeUnit;
import kotlin.jvm.functions.Function1;
import kotlin.jvm.internal.ALambdaS909S0100000_25;
import kotlin.jvm.internal.Intrinsics;
import kotlin.jvm.internal.Reflection;
import kotlin.reflect.KClass;

/* renamed from: X.0eo5, reason: invalid class name and case insensitive filesystem */
/* loaded from: classes19.dex */
public final class C1107100eo5 extends AbstractC1103300ehx<Long> implements InterfaceC774730UKm {
    public final long c = 1000;
    public boolean d;
    public Disposable e;
    public long f;
    public boolean g;
    public String h;
    public C1102740eh3 i;
    public C1104270ejW j;

    @Override // X.AbstractC1103300ehx, X.InterfaceC1103330ei0
    public final void LJIIL(LifecycleOwner lifecycleOwner, Observer<Long> observer) {
        Intrinsics.checkNotNullParameter(lifecycleOwner, "lifecycleOwner");
        Intrinsics.checkNotNullParameter(observer, "observer");
        ALog.i("PlayerTimeLiveData", "startRecord");
        if (this.e == null) {
            Observable<Long> observableInterval = Observable.interval(this.c, TimeUnit.MILLISECONDS);
            final PlayerTimeLiveData$startRecord$1 playerTimeLiveData$startRecord$1 = (PlayerTimeLiveData$startRecord$1) new Function1<Long, Boolean>() { // from class: com.ss.android.ugc.aweme.campaign_impl.event.PlayerTimeLiveData$startRecord$1
                @Override // kotlin.jvm.functions.Function1
                public /* bridge */ /* synthetic */ Boolean invoke(Long l) {
                    Long it = l;
                    Intrinsics.checkNotNullParameter(it, "it");
                    return Boolean.valueOf(!AppMonitor.INSTANCE.isAppBackground());
                }
            };
            this.e = observableInterval.filter(new Predicate(playerTimeLiveData$startRecord$1) { // from class: X.0eo8
                public final /* synthetic */ Function1 a;

                {
                    Intrinsics.checkNotNullParameter(playerTimeLiveData$startRecord$1, "function");
                    this.a = playerTimeLiveData$startRecord$1;
                }

                @Override // io.reactivex.functions.Predicate
                public final /* synthetic */ boolean test(Object obj) {
                    return ((Boolean) this.a.invoke(obj)).booleanValue();
                }
            }).observeOn(Schedulers.io()).subscribe(new AConsumerS112S0100000_25((Function1) new ALambdaS909S0100000_25(this, 56), 31), new AConsumerS112S0100000_25((Function1) PlayerTimeLiveData$startRecord$3.INSTANCE, 31));
            C1039703vE.LIZ.getClass();
            ConcurrentHashMap<KClass<?>, Object> concurrentHashMap = C1039703vE.LIZIZ;
            Object obj = concurrentHashMap.get(Reflection.getOrCreateKotlinClass(C0UN5.class));
            if (obj == null) {
                CampaignLogger campaignLogger = CampaignLogger.INSTANCE;
                StringBuilder sb = StringBuilderCache.get();
                sb.append("inject not found: ");
                sb.append(Reflection.getOrCreateKotlinClass(C0UN5.class).getQualifiedName());
                campaignLogger.e("CampaignServiceManager", StringBuilderCache.release(sb));
            }
            Object obj2 = null;
            if (!(obj instanceof C0UN5)) {
                obj = null;
            }
            InterfaceC1103320ehz interfaceC1103320ehz = (InterfaceC1103320ehz) obj;
            if (interfaceC1103320ehz != null) {
                ALog.i("PlayerTimeLiveData", "add PlayerStatusLiveData");
                interfaceC1103320ehz.LIZJ(new InterfaceC1101920efj<C1102740eh3>() { // from class: X.0eo6
                    @Override // X.InterfaceC1101920efj
                    public final void onChange(C1102740eh3 c1102740eh3) {
                        C1102740eh3 value = c1102740eh3;
                        Intrinsics.checkNotNullParameter(value, "value");
                        C1107100eo5 c1107100eo5 = this.LIZ;
                        c1107100eo5.i = value;
                        c1107100eo5.LJIILIIL(value, c1107100eo5.j);
                    }
                });
            }
            Object obj3 = concurrentHashMap.get(Reflection.getOrCreateKotlinClass(InterfaceC1107040enz.class));
            if (obj3 == null) {
                CampaignLogger campaignLogger2 = CampaignLogger.INSTANCE;
                StringBuilder sb2 = StringBuilderCache.get();
                sb2.append("inject not found: ");
                sb2.append(Reflection.getOrCreateKotlinClass(InterfaceC1107040enz.class).getQualifiedName());
                campaignLogger2.e("CampaignServiceManager", StringBuilderCache.release(sb2));
            }
            if (obj3 instanceof InterfaceC1107040enz) {
                obj2 = obj3;
            }
            InterfaceC1103320ehz interfaceC1103320ehz2 = (InterfaceC1103320ehz) obj2;
            if (interfaceC1103320ehz2 != null) {
                interfaceC1103320ehz2.LIZJ(new InterfaceC1101920efj<C1104270ejW>() { // from class: X.0eo7
                    @Override // X.InterfaceC1101920efj
                    public final void onChange(C1104270ejW c1104270ejW) {
                        C1104270ejW info = c1104270ejW;
                        Intrinsics.checkNotNullParameter(info, "info");
                        C1107100eo5 c1107100eo5 = this.LIZ;
                        c1107100eo5.j = info;
                        c1107100eo5.LJIILIIL(c1107100eo5.i, info);
                    }
                });
            }
        } else {
            ALog.i("PlayerTimeLiveData", "has init");
        }
        super.LJIIL(lifecycleOwner, observer);
    }

    public final void LJIILIIL(C1102740eh3 c1102740eh3, C1104270ejW c1104270ejW) {
        StringBuilder sb = StringBuilderCache.get();
        sb.append(" onStateChange：");
        sb.append(c1102740eh3);
        sb.append(",info:");
        sb.append(c1104270ejW);
        ALog.i("PlayerTimeLiveData", StringBuilderCache.release(sb));
        if (c1102740eh3 != null && c1104270ejW != null) {
            String str = c1104270ejW.LIZ;
            if (str != null && str.length() != 0 && !Intrinsics.areEqual(this.h, c1104270ejW.LIZ)) {
                ALog.i("PlayerTimeLiveData", "video change reset");
                this.g = false;
                this.f = 0L;
                LIZ(0L);
                this.d = false;
            } else if (Intrinsics.areEqual(c1102740eh3.LIZJ, "complete")) {
                ALog.i("PlayerTimeLiveData", "pausePlay");
                this.g = false;
                this.d = true;
            } else if (!this.d) {
                if (c1102740eh3.LIZ) {
                    ALog.i("PlayerTimeLiveData", "startPlay");
                    this.g = true;
                } else {
                    ALog.i("PlayerTimeLiveData", "pausePlay");
                    this.g = false;
                }
            }
            String str2 = c1104270ejW.LIZ;
            if (str2 != null && str2.length() != 0) {
                this.h = c1104270ejW.LIZ;
                return;
            }
            return;
        }
        ALog.i("PlayerTimeLiveData", "video change reset");
        this.g = false;
        this.f = 0L;
        LIZ(0L);
    }
}

package X;

import X.InterfaceC2241121Cgt;
import com.bytedance.common.profilesdk.ProfileManager;
import com.bytedance.memoryx.StringBuilderCache;
import com.ss.android.ugc.aweme.notice.api.NoticeManager;
import com.ss.android.ugc.aweme.socialnotice.bean.BaseNotice;
import com.ss.android.ugc.aweme.socialnotice.bean.NoticeResponse;
import com.ss.android.ugc.aweme.socialnotice.cache.NoticeListCacheManager;
import com.ss.android.ugc.aweme.socialnotice.expriment.NoticeConsistencyUnreadMonitorExp;
import com.ss.android.ugc.aweme.socialnotice.expriment.NoticeRequestTimingOpt;
import com.ss.android.ugc.aweme.socialnotice.expriment.NoticeVHDeserializeMobParamOptExperiment;
import com.ss.android.ugc.aweme.socialnotice.quick.repository.datasource.AbsNoticeDataSource;
import io.reactivex.Single;
import io.reactivex.SingleEmitter;
import io.reactivex.SingleOnSubscribe;
import io.reactivex.disposables.Disposable;
import java.util.ArrayList;
import java.util.LinkedHashMap;
import java.util.List;
import kotlin.Lazy;
import kotlin.LazyKt__LazyJVMKt;
import kotlin.jvm.internal.AFLambdaS346S0000000_48;
import kotlin.jvm.internal.ALambdaS513S0200000_40;
import kotlin.jvm.internal.ALambdaS879S0100000_48;
import kotlin.jvm.internal.Intrinsics;

/* renamed from: X.1Cgo, reason: invalid class name and case insensitive filesystem */
/* loaded from: classes44.dex */
public final class C2241071Cgo implements InterfaceC2241131Cgu<NoticeResponse>, InterfaceC2241151Cgw<NoticeResponse> {
    public final InterfaceC2241031Cgk LIZ;
    public final C2241141Cgv LIZIZ;
    public final C2241101Cgr<NoticeResponse> LIZJ;
    public final Lazy LIZLLL;
    public final Lazy LJ;
    public boolean LJFF;
    public final List<BaseNotice> LJI;
    public final Lazy LJII;
    public final InterfaceC2241121Cgt LJIIIIZZ;

    @Override // X.InterfaceC2241151Cgw
    public final boolean LIZIZ(String str) {
        return this.LIZJ.LIZIZ(str);
    }

    @Override // X.InterfaceC2241151Cgw
    public final List<BaseNotice> LIZJ() {
        return this.LIZJ.LIZJ();
    }

    @Override // X.InterfaceC2241151Cgw
    public final boolean LIZLLL() {
        return this.LIZJ.LIZLLL();
    }

    @Override // X.InterfaceC2241151Cgw
    public final void LJFF(C2240691CgC notice) {
        Intrinsics.checkNotNullParameter(notice, "notice");
        this.LIZJ.LJFF(notice);
    }

    @Override // X.InterfaceC2241151Cgw
    public final void clear() {
        this.LIZJ.clear();
    }

    @Override // X.InterfaceC2241151Cgw
    public final C14G8 LJ() {
        return this.LIZJ.LIZ;
    }

    @Override // X.InterfaceC2241131Cgu
    public final void loadMore() {
        ((C2240941Cgb) this.LIZLLL.getValue()).LJI(new C318860CVd(null), null);
    }

    @Override // X.InterfaceC2241131Cgu
    public final void unBind() {
        ((AbsNoticeDataSource) this.LJ.getValue()).LIZIZ();
        ((AbsNoticeDataSource) this.LIZLLL.getValue()).LIZIZ();
    }

    @Override // X.InterfaceC2241131Cgu
    public final void LIZ(boolean z) {
        String str;
        String str2;
        int iLJI;
        C2241441ChP c2241441ChP;
        String str3;
        String str4;
        Disposable disposableLJ;
        String str5 = null;
        if (z) {
            final C14G4 c14g4 = (C14G4) this.LJ.getValue();
            C2241511ChW c2241511ChW = this.LIZIZ.a;
            if (c2241511ChW != null) {
                str3 = c2241511ChW.LIZLLL;
            } else {
                str3 = null;
            }
            c14g4.LJIIIZ = str3;
            StringBuilder sb = StringBuilderCache.get();
            sb.append("notice cache refresh start ==> reqSubType: ");
            sb.append(c14g4.LJ);
            sb.append(" isLoading: ");
            sb.append(c14g4.LIZLLL);
            C20277214Fr.LIZJ(StringBuilderCache.release(sb));
            c14g4.LIZLLL = true;
            c14g4.LIZJ = 1;
            final InterfaceC2241121Cgt interfaceC2241121CgtLIZ = C159V.LIZ("notice_pss_cache_load_duration");
            interfaceC2241121CgtLIZ.start();
            LinkedHashMap linkedHashMap = new LinkedHashMap();
            linkedHashMap.put("fragment_version", "V2");
            linkedHashMap.put("refresh_group", String.valueOf(c14g4.LIZIZ));
            interfaceC2241121CgtLIZ.LIZ(linkedHashMap);
            Lazy lazy = NoticeListCacheManager.LIZ;
            if (NoticeListCacheManager.LIZIZ().LIZIZ(c14g4.LIZIZ) != null) {
                str4 = ProfileManager.VERSION;
            } else {
                str4 = "0";
            }
            linkedHashMap.put("cache_loaded", str4);
            if (NoticeVHDeserializeMobParamOptExperiment.LIZ()) {
                Single singleCreate = Single.create(new SingleOnSubscribe() { // from class: com.ss.android.ugc.aweme.socialnotice.quick.repository.datasource.NoticeCacheDataSource$refresh$1
                    @Override // io.reactivex.SingleOnSubscribe
                    public final void subscribe(SingleEmitter<NoticeResponse> emitter) {
                        Intrinsics.checkNotNullParameter(emitter, "emitter");
                        Lazy lazy2 = NoticeListCacheManager.LIZ;
                        NoticeListCacheManager.LIZJ(c14g4.LIZIZ, new ALambdaS513S0200000_40(interfaceC2241121CgtLIZ, (InterfaceC2241121Cgt) emitter, (SingleEmitter<NoticeResponse>) 47));
                    }
                });
                Intrinsics.checkNotNullExpressionValue(singleCreate, "create(...)");
                disposableLJ = c14g4.LJ(AbsNoticeDataSource.LIZJ(c14g4.LIZLLL(singleCreate)));
            } else {
                Single singleCreate2 = Single.create(new SingleOnSubscribe() { // from class: com.ss.android.ugc.aweme.socialnotice.quick.repository.datasource.NoticeCacheDataSource$refresh$2
                    @Override // io.reactivex.SingleOnSubscribe
                    public final void subscribe(SingleEmitter<NoticeResponse> emitter) {
                        Intrinsics.checkNotNullParameter(emitter, "emitter");
                        Lazy lazy2 = NoticeListCacheManager.LIZ;
                        NoticeListCacheManager.LIZJ(c14g4.LIZIZ, new ALambdaS513S0200000_40(interfaceC2241121CgtLIZ, (InterfaceC2241121Cgt) emitter, (SingleEmitter<NoticeResponse>) 48));
                    }
                });
                Intrinsics.checkNotNullExpressionValue(singleCreate2, "create(...)");
                disposableLJ = c14g4.LJ(c14g4.LIZLLL(AbsNoticeDataSource.LIZJ(singleCreate2)));
            }
            c14g4.LJFF = disposableLJ;
        }
        if (this.LJFF) {
            str = "req_subtype_init";
            InterfaceC2241121Cgt interfaceC2241121Cgt = this.LJIIIIZZ;
            if (interfaceC2241121Cgt != null) {
                interfaceC2241121Cgt.LIZIZ("network_start_request_stage");
            }
        } else {
            str = "req_subtype_refresh_real";
        }
        if (NoticeConsistencyUnreadMonitorExp.LIZ()) {
            boolean z2 = this.LJFF;
            int i = !z2 ? 1 : 0;
            if (z2) {
                C2241141Cgv c2241141Cgv = this.LIZIZ;
                if (c2241141Cgv != null && (c2241441ChP = c2241141Cgv.b) != null) {
                    iLJI = c2241441ChP.LJII;
                } else {
                    iLJI = -1;
                }
            } else {
                int[] iArr = {C2241431ChO.LJ(this.LIZIZ)};
                Lazy lazy2 = NoticeManager.LIZ;
                iLJI = NoticeManager.LJI(iArr);
            }
            C194880116d.LIZ(C2241431ChO.LJ(this.LIZIZ), i).LIZIZ(iLJI);
        }
        Lazy lazy3 = NoticeRequestTimingOpt.LIZ;
        if (((Boolean) lazy3.getValue()).booleanValue()) {
            C2240941Cgb c2240941Cgb = (C2240941Cgb) this.LIZLLL.getValue();
            C2241511ChW c2241511ChW2 = this.LIZIZ.a;
            if (c2241511ChW2 != null) {
                str2 = c2241511ChW2.LIZLLL;
            } else {
                str2 = null;
            }
            c2240941Cgb.LJII(new C318860CVd(str2), str);
        }
        this.LIZ.LIZJ(z);
        this.LJFF = false;
        if (!((Boolean) lazy3.getValue()).booleanValue()) {
            C2240941Cgb c2240941Cgb2 = (C2240941Cgb) this.LIZLLL.getValue();
            C2241511ChW c2241511ChW3 = this.LIZIZ.a;
            if (c2241511ChW3 != null) {
                str5 = c2241511ChW3.LIZLLL;
            }
            c2240941Cgb2.LJII(new C318860CVd(str5), str);
        }
    }

    public C2241071Cgo(C2241191Ch0 callback, C2241141Cgv nCtx) {
        C2241101Cgr<NoticeResponse> c2241101Cgr = new C2241101Cgr<>();
        Intrinsics.checkNotNullParameter(callback, "callback");
        Intrinsics.checkNotNullParameter(nCtx, "nCtx");
        this.LIZ = callback;
        this.LIZIZ = nCtx;
        this.LIZJ = c2241101Cgr;
        this.LIZLLL = LazyKt__LazyJVMKt.lazy(new ALambdaS879S0100000_48(this, 541));
        this.LJ = LazyKt__LazyJVMKt.lazy(new ALambdaS879S0100000_48(this, 540));
        this.LJFF = true;
        this.LJI = new ArrayList();
        this.LJII = LazyKt__LazyJVMKt.lazy(AFLambdaS346S0000000_48.get$arr$(629));
        this.LJIIIIZZ = C159V.LIZIZ();
    }
}

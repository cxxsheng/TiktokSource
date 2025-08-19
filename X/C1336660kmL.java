package X;

import android.os.SystemClock;
import androidx.lifecycle.MutableLiveData;
import androidx.lifecycle.ViewModel;
import com.bytedance.ies.ugc.aweme.plugin.v2.ext.ServiceManagerExt;
import com.ss.android.ugc.aweme.common.presenter.BaseListPresenter;
import com.ss.android.ugc.aweme.feed.model.Aweme;
import com.ss.android.ugc.aweme.music.model.MusicDetail;
import com.ss.android.ugc.aweme.music.pagedata.MusicDetailFragmentData;
import com.ss.android.ugc.aweme.music.utils.MusicPageReqUtils;
import com.ss.android.ugc.aweme.services.ITemplateService;
import java.util.LinkedHashMap;
import java.util.List;
import kotlin.jvm.internal.Reflection;
import kotlin.reflect.KProperty;

/* renamed from: X.0kmL, reason: invalid class name and case insensitive filesystem */
/* loaded from: classes22.dex */
public final class C1336660kmL extends ViewModel {
    public MusicDetailFragmentData a;
    public String f;
    public final MutableLiveData<List<C1336790kmY>> c = new MutableLiveData<>();
    public final MutableLiveData<List<MusicDetail>> d = new MutableLiveData<>();
    public final MutableLiveData<List<Aweme>> e = new MutableLiveData<>();
    public final MutableLiveData<Boolean> g = new MutableLiveData<>(Boolean.FALSE);
    public final MutableLiveData<AbstractC1336680kmN> h = new MutableLiveData<>(C1336710kmQ.LIZ);
    public final C1336670kmM b = new BaseListPresenter<C1336750kmU>() { // from class: X.0kmM
        @Override // com.ss.android.ugc.aweme.common.presenter.BaseListPresenter, X.C2244551CmQ, X.InterfaceC410620Fwf
        public final void onSuccess() {
            T t2 = this.mModel;
            if (t2 == 0) {
                return;
            }
            this.a.c.setValue(((C1336750kmU) t2).f);
            this.a.e.setValue(((C1336750kmU) this.mModel).getAwemeList());
            if (this.a.d.getValue() == null) {
                this.a.d.setValue(((C1336750kmU) this.mModel).g);
            }
            C1336660kmL c1336660kmL = this.a;
            if (c1336660kmL.f == null) {
                c1336660kmL.f = ((C1336750kmU) this.mModel).h;
            }
            int listQueryType = ((AbstractC1023460cdB) this.mModel).getListQueryType();
            if (listQueryType != 1) {
                if (listQueryType != 4 && listQueryType != 6 && listQueryType != 8) {
                    return;
                }
                if (((AbstractC1023460cdB) this.mModel).isHasMore() && !((AbstractC1023460cdB) this.mModel).isNewDataEmpty()) {
                    this.a.h.setValue(C1336700kmP.LIZ);
                    return;
                } else {
                    this.a.h.setValue(C1336730kmS.LIZ);
                    return;
                }
            }
            if (((AbstractC1023460cdB) this.mModel).isDataEmpty()) {
                this.a.h.setValue(C1336730kmS.LIZ);
            } else if (((AbstractC1023460cdB) this.mModel).isHasMore()) {
                this.a.h.setValue(C1336700kmP.LIZ);
                this.a.Yk1(true);
            } else {
                this.a.h.setValue(C1336730kmS.LIZ);
            }
        }

        @Override // com.ss.android.ugc.aweme.common.presenter.BaseListPresenter, X.C2244551CmQ, X.InterfaceC410620Fwf
        public final void onFailed(Exception exc) {
            if (this.mModel == 0) {
                return;
            }
            this.a.h.setValue(new C1336690kmO(exc));
        }
    };

    public final void Yk1(boolean z) {
        int i;
        MusicDetailFragmentData musicDetailFragmentData = this.a;
        if (musicDetailFragmentData == null) {
            onFailed(new Exception("page params is null"));
            return;
        }
        if (z) {
            i = 4;
        } else {
            SystemClock.elapsedRealtime();
            i = 1;
        }
        C1336670kmM c1336670kmM = this.b;
        Object[] objArr = new Object[2];
        objArr[0] = Integer.valueOf(i);
        C1338870kpu c1338870kpuLIZIZ = MusicPageReqUtils.LIZIZ(musicDetailFragmentData);
        Boolean boolValueOf = Boolean.valueOf(C1336800kmZ.LJI(musicDetailFragmentData));
        C1338970kq4 c1338970kq4 = c1338870kpuLIZIZ.LJIJI;
        KProperty<?>[] kPropertyArr = C1338870kpu.LJJIFFI;
        c1338970kq4.LIZJ(c1338870kpuLIZIZ, kPropertyArr[10], boolValueOf);
        c1338870kpuLIZIZ.LJIJJ.LIZJ(c1338870kpuLIZIZ, kPropertyArr[11], this.f);
        c1338870kpuLIZIZ.LJIJJLI.LIZJ(c1338870kpuLIZIZ, kPropertyArr[12], C1336800kmZ.LIZLLL(musicDetailFragmentData.getAweme()));
        ITemplateService iTemplateService = (ITemplateService) ServiceManagerExt.getOrNull(Reflection.getOrCreateKotlinClass(ITemplateService.class));
        if (iTemplateService != null) {
            c1338870kpuLIZIZ.LJIL.LIZJ(c1338870kpuLIZIZ, kPropertyArr[13], iTemplateService.getEffectSdkVersion());
            c1338870kpuLIZIZ.LJJ.LIZJ(c1338870kpuLIZIZ, kPropertyArr[14], iTemplateService.cutSameFeatureBits());
        }
        LinkedHashMap linkedHashMap = new LinkedHashMap();
        if (!C1336800kmZ.LJI(musicDetailFragmentData)) {
            linkedHashMap.put("enter_from", "single_song_loadmore");
            linkedHashMap.put("shoot_way", "single_song_loadmore");
            linkedHashMap.put("shoot_enter_method", "music_feed");
            linkedHashMap.put("shoot_enter_from", "single_song_loadmore");
            linkedHashMap.put("enter_method", "click_loadmore_publish");
            String musicUnavailableReason = musicDetailFragmentData.getMusicUnavailableReason();
            if (musicUnavailableReason != null) {
                linkedHashMap.put("not_available_reason", musicUnavailableReason);
            }
        }
        c1338870kpuLIZIZ.LJJI.LIZJ(c1338870kpuLIZIZ, kPropertyArr[15], C1336800kmZ.LIZJ(musicDetailFragmentData, linkedHashMap));
        objArr[1] = c1338870kpuLIZIZ;
        c1336670kmM.sendRequest(objArr);
        this.h.setValue(C1336720kmR.LIZ);
    }
}

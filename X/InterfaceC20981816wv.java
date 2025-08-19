package X;

import com.bytedance.android.live.base.model.Extra;
import com.bytedance.android.live.network.response.ExtraResponse;
import com.bytedance.android.livesdk.link.model.IAnchorLinkSettings;
import com.bytedance.android.livesdk.link.model.IBattleDataConfigResponse;
import com.bytedance.android.livesdk.link.model.IChangeMultiPkTeamResponse;
import com.bytedance.android.livesdk.link.model.ICutShortCount;
import com.bytedance.android.livesdk.link.model.IInterComData;
import com.bytedance.android.livesdk.link.model.ILinkAutoMatchModel;
import com.bytedance.android.livesdk.link.model.IListRivalsSearchData;
import com.bytedance.android.livesdk.link.model.IPropInfoNotifyResponse;
import io.reactivex.Observable;
import java.util.List;
import java.util.Map;

/* renamed from: X.16wv, reason: invalid class name and case insensitive filesystem */
/* loaded from: classes39.dex */
public interface InterfaceC20981816wv {
    public static final C20984516xM LIZ = C20984516xM.LIZ;

    Observable LIZ(int i, long j, long j2, String str);

    Observable LIZIZ(long j, long j2, int i, long j3);

    Observable LIZJ(long j, long j2, long j3, int i, int i2);

    Observable<ExtraResponse<IChangeMultiPkTeamResponse, Extra>> LIZLLL(long j, long j2, String str);

    Observable LJ();

    Observable LJFF(long j, long j2, String str, int i, long j3, String str2, String str3);

    Observable LJI(int i, long j, long j2, String str);

    Observable LJII(long j, boolean z, int i, long j2, long j3, String str, int i2, String str2);

    Observable LJIIIIZZ(int i, long j, int i2, long j2, String str);

    Observable<ExtraResponse<IPropInfoNotifyResponse, Extra>> LJIIIZ(int i, long j, long j2, String str);

    Observable LJIIJ(int i, long j, int i2, long j2, String str);

    Observable LJIIJJI(int i, String str, String str2, int i2, int i3, int i4, int i5, String str3, String str4);

    Observable LJIIL(int i, long j, List list, long j2, int i2);

    Observable LJIILIIL(long j, long j2, int i, int i2, List list, String str);

    Observable LJIILJJIL(long j, long j2, int i, long j3, String str, long j4, int i2, int i3, int i4);

    Observable LJIILL(long j, String str);

    Observable LJIILLIIL(long j, long j2, String str, String str2);

    Observable<ExtraResponse<Object, Extra>> LJIIZILJ(int i, String str, long j, long j2, long j3, long j4, int i2, int i3);

    Observable LJIJ(long j, long j2, int i, boolean z, String str, long j3, String str2);

    Observable LJIJI(String str);

    Observable LJIJJ(long j, long j2, int i, boolean z, String str, long j3);

    Observable LJIJJLI(int i, long j, long j2, String str);

    Observable LJIL(int i, long j, String str);

    Observable LJJ();

    Observable LJJI(int i, String str);

    Observable LJJIFFI(int i, int i2, String str);

    Observable LJJII(int i, long j, long j2, boolean z);

    Observable LJJIII(long j, long j2, String str, int i, String str2, String str3, Long l, String str4, int i2, Map map);

    Observable LJJIIJ(int i, int i2, List list);

    Observable<ExtraResponse<Object, Extra>> LJJIIJZLJL(long j, long j2, String str, String str2);

    Observable LJJIIZ(int i, long j, long j2, String str);

    Observable LJJIIZI(long j, long j2, boolean z, boolean z2);

    Observable<ExtraResponse<IBattleDataConfigResponse, Extra>> LJJIJ(int i);

    Observable LJJIJIIJI(int i, long j, int i2, long j2, long j3, String str);

    Observable<ExtraResponse<ILinkAutoMatchModel, C0AU1>> LJJIJIIJIL(long j, int i, int i2, int i3, boolean z, String str, int i4, List<C779550UbG> list, int i5, String str2, String str3, String str4);

    Observable LJJIJIL(int i, String str);

    Observable LJJIJL(String str, int i, long j, long j2, int i2, int i3, int i4);

    Observable LJJIJLIJ(int i, String str, long j, Map map);

    Observable LJJIL(int i, long j, String str, String str2);

    Observable LJJIZ(int i, String str, long j, Map map);

    Observable LJJJ(int i, String str, long j, long j2, String str2, String str3);

    Observable<ExtraResponse<ICutShortCount, Extra>> LJJJI();

    Observable LJJJIL(int i, String str);

    Observable LJJJJ(int i, long j, int i2, long j2, String str);

    Observable LJJJJI(long j, long j2, int i);

    Observable LJJJJIZL(int i, String str, String str2, String str3, long j, long j2, String str4);

    Observable LJJJJJ(int i, int i2, boolean z, int i3, String str, int i4);

    Observable<ExtraResponse<Object, Extra>> LJJJJJL(long j, long j2);

    Observable<ExtraResponse<Object, Extra>> feedback(Map<String, ? extends Object> map);

    Observable<ExtraResponse<IAnchorLinkSettings, Extra>> getAnchorLinkSetting(long j, String str);

    Observable<ExtraResponse<IInterComData, Extra>> intercomClose(long j, long j2);

    Observable<ExtraResponse<IInterComData, Extra>> intercomInvite(long j, long j2);

    Observable<ExtraResponse<IListRivalsSearchData, Extra>> searchRivals(String str, int i, int i2, String str2, String str3, int i3);

    Observable<ExtraResponse<Object, Extra>> updateLinkMicConfig(long j, long j2, String str, boolean z, boolean z2);
}

package X;

import com.bytedance.android.live.api.IImageModel;
import com.bytedance.android.livesdk.gift.model.IGift;
import com.bytedance.android.livesdk.gift.model.IGiftPage;
import com.bytedance.android.livesdk.gift.platform.core.model.ReceiverType;
import java.util.LinkedHashMap;
import java.util.List;
import java.util.Map;

/* renamed from: X.0skx, reason: invalid class name and case insensitive filesystem */
/* loaded from: classes27.dex */
public interface InterfaceC1643320skx extends InterfaceC1610706Cg {
    String A1(int i);

    void L3(long j, int i, int i2, ReceiverType receiverType);

    List<C1644710snC> LJIJI();

    void LJJ(List<? extends IGift> list);

    Map<Long, LinkedHashMap<Integer, IGift>> LJJIL();

    int LJJJI();

    IImageModel LJLJL();

    void LLJILLL(List<? extends IGift> list);

    IGift LLJJLIIIJLLLLLLLZ(String str);

    void LLLIL(C1643570slM c1643570slM, int i, int i2, boolean z, List<? extends IGiftPage> list, ReceiverType receiverType, boolean z2, List<Long> list2, Integer num, long j, long j2, String str);

    void LLLILZJ(List<? extends IGift> list);

    void LLLLJI(int i);

    IGiftPage LLZL(int i);

    void LLZLLIL(IGift iGift);

    C1643700slZ b();

    void e0(Map<Integer, ? extends C1643570slM> map);

    Map<String, String> getExtraParam();

    List<IGift> getStickerGifts();

    IGift h1(long j, Integer num);

    boolean isGiftListLoaded();

    Map<String, Long> j0();

    IGift t0(long j);

    IGift w(long j, Integer num);
}

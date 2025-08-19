package com.bytedance.android.livesdk.dislike;

import X.C07D3;
import X.C07FQ;
import X.C07LA;
import X.C07MI;
import X.C07MJ;
import X.C07MK;
import X.C07MO;
import X.C1621630sBy;
import X.C1802606uz;
import android.content.Context;
import android.content.DialogInterface;
import android.text.TextUtils;
import com.bytedance.android.live.base.model.longpresspanel.ItemConfig;
import com.bytedance.android.live.base.model.longpresspanel.ItemIdentity;
import com.bytedance.android.live.base.model.longpresspanel.LiveLongPressItemType;
import com.bytedance.android.live.room.api.login.ILoginGuideService;
import com.bytedance.android.livesdk.config.LiveSettingUnloginSceneGuide;
import com.bytedance.android.livesdk.dislike.action.OptionAction;
import com.bytedance.android.livesdkapi.ILiveLongPressPanelService;
import com.bytedance.android.livesdkapi.depend.model.live.Room;
import java.util.ArrayList;
import java.util.Iterator;
import java.util.List;
import java.util.Map;
import kotlin.jvm.internal.ALambdaS226S0300000_3;
import kotlin.jvm.internal.ALambdaS476S0200000_3;
import kotlin.jvm.internal.ALambdaS581S0200000_3;
import kotlin.jvm.internal.ALambdaS834S0100000_3;
import kotlin.jvm.internal.ALambdaS887S0100000_3;
import kotlin.jvm.internal.Intrinsics;

/* loaded from: classes34.dex */
public final class LiveLongPressPanelService implements ILiveLongPressPanelService {
    @Override // com.bytedance.android.livesdkapi.ILiveLongPressPanelService
    public boolean isNewLiveLongPressPanelEnable() {
        return C07MK.LIZJ();
    }

    @Override // com.bytedance.android.livesdkapi.ILiveLongPressPanelService
    public boolean isUnloginPanelAlign2New() {
        return LiveSettingUnloginSceneGuide.alignNewPanelEnable();
    }

    @Override // com.bytedance.android.livesdkapi.ILiveLongPressPanelService
    public boolean enableDouplus() {
        Boolean value = C07FQ.LIZ.getValue();
        Intrinsics.checkNotNullExpressionValue(value, "getValue(...)");
        return value.booleanValue();
    }

    @Override // com.bytedance.android.livesdkapi.ILiveLongPressPanelService
    public int getLiveLongPressPanelStyle() {
        Integer num = C07MO.LIZ.getValue().LIZ;
        if (num != null) {
            return num.intValue();
        }
        return 0;
    }

    @Override // com.bytedance.android.livesdkapi.ILiveLongPressPanelService
    public List<String> getLiveFeedItemList() {
        List<ItemConfig> listLIZ = C07MK.LIZ();
        ArrayList arrayList = new ArrayList();
        Iterator<T> it = listLIZ.iterator();
        while (it.hasNext()) {
            String identity = ((ItemConfig) it.next()).getIdentity();
            if (identity != null) {
                arrayList.add(identity);
            }
        }
        return arrayList;
    }

    @Override // com.bytedance.android.livesdkapi.ILiveLongPressPanelService
    public void logDouPlusShow(int i) {
        C07D3.LIZIZ(i);
    }

    @Override // com.bytedance.android.livesdkapi.ILiveLongPressPanelService
    public boolean needLogin(C07LA entrance) {
        Intrinsics.checkNotNullParameter(entrance, "entrance");
        ILoginGuideService.Companion.getClass();
        ILoginGuideService iLoginGuideServiceLIZ = C1802606uz.LIZ();
        if (iLoginGuideServiceLIZ != null) {
            return iLoginGuideServiceLIZ.intercept(entrance);
        }
        return false;
    }

    @Override // com.bytedance.android.livesdkapi.ILiveLongPressPanelService
    public void clickDouPlus(long j, String secUid, Context context) {
        Intrinsics.checkNotNullParameter(secUid, "secUid");
        Intrinsics.checkNotNullParameter(context, "context");
        C07D3.LIZ();
        C07D3.LIZJ(j, context, secUid);
    }

    @Override // com.bytedance.android.livesdkapi.ILiveLongPressPanelService
    public C07MI getFeedLongPressPanelParams(C07MI liveLongPressPanelParams, Room room, Map<String, String> map) {
        boolean hasLandingPage;
        Integer imgRes;
        Intrinsics.checkNotNullParameter(liveLongPressPanelParams, "liveLongPressPanelParams");
        Iterator it = ((ArrayList) liveLongPressPanelParams.LIZ).iterator();
        while (it.hasNext()) {
            C07MJ c07mj = (C07MJ) it.next();
            ItemIdentity itemIdentity = c07mj.LIZ;
            ItemType[] itemTypeArrValues = ItemType.values();
            int length = itemTypeArrValues.length;
            int i = 0;
            while (true) {
                if (i >= length) {
                    break;
                }
                ItemType itemType = itemTypeArrValues[i];
                if (itemType.getIdentity() == itemIdentity) {
                    c07mj.LIZIZ = itemType.getPriority(true).intValue();
                    if (itemType.getIdentity() == ItemIdentity.REPORT) {
                        hasLandingPage = true;
                    } else {
                        hasLandingPage = itemType.getHasLandingPage();
                    }
                    c07mj.LJFF = hasLandingPage;
                    Integer numValueOf = Integer.valueOf(c07mj.LIZJ);
                    if (numValueOf.intValue() == 0) {
                        numValueOf.intValue();
                        c07mj.LIZJ = itemType.getItemType(true).intValue();
                    }
                    c07mj.LJ = itemType.getClearColorFilter();
                    Integer numValueOf2 = Integer.valueOf(c07mj.LIZLLL);
                    if (numValueOf2.intValue() == LiveLongPressItemType.NORMAL.getValue()) {
                        numValueOf2.intValue();
                        c07mj.LIZLLL = itemType.getItemType().getValue();
                    }
                    if (TextUtils.isEmpty(c07mj.LJII)) {
                        c07mj.LJII = itemType.getDesc();
                    }
                    if (c07mj.LJI == null && (imgRes = itemType.getImgRes()) != null) {
                        c07mj.LJI = C1621630sBy.LJIIJJI(imgRes.intValue());
                    }
                } else {
                    i++;
                }
            }
            if (c07mj.LJIIIIZZ == null) {
                c07mj.LJIIIIZZ = new ALambdaS226S0300000_3(c07mj, (OptionAction) null, room, 20);
                c07mj.LJIIJ = new ALambdaS887S0100000_3((OptionAction) null, 745);
                c07mj.LJIIIZ = new ALambdaS834S0100000_3((OptionAction) null, 337);
            }
        }
        liveLongPressPanelParams.LIZIZ = new ALambdaS581S0200000_3(room, (Room) map, (Map<String, String>) 0);
        liveLongPressPanelParams.LIZJ = new ALambdaS476S0200000_3(room, (Room) map, (Map<String, String>) 102);
        liveLongPressPanelParams.LIZLLL = new DialogInterface.OnDismissListener() { // from class: X.07MP
            @Override // android.content.DialogInterface.OnDismissListener
            public final void onDismiss(DialogInterface dialogInterface) {
                C1484260ocP.LIZLLL("LiveLongPressPanelHelper", "feed long press panel dismiss", false);
            }
        };
        return liveLongPressPanelParams;
    }
}

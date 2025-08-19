package com.bytedance.android.livesdk.gift.model;

import X.C0A2Z;
import X.C0AOA;
import X.C21247217yd;
import X.C21247617yh;
import X.C21247817yj;
import X.C21247917yk;
import X.C260360A2d;
import X.C260390A2g;
import X.InterfaceC21248117ym;
import X.InterfaceC21248217yn;
import X.InterfaceC21252217zR;
import Y.AObjectS332S0100000_43;
import com.bytedance.tools.kcp.modelx.runtime.FlexModel;
import com.bytedance.tools.kcp.modelx.runtime.internal.json.FlexModelTypeAdapterFactory;
import com.google.gson.annotations.JsonAdapter;
import java.util.ArrayList;
import kotlin.jvm.internal.Reflection;

@JsonAdapter(FlexModelTypeAdapterFactory.class)
/* loaded from: classes51.dex */
public interface GiftPreviewInfo extends FlexModel<GiftPreviewInfo> {
    public static final C0AOA Companion = new Object() { // from class: X.0AOA
    };
    public static final long LOCKED_GRAY;
    public static final long LOCKED_NORMAL;
    public static final InterfaceC21248117ym<GiftPreviewInfo> META;
    public static final long UNLOCKED;
    public static final InterfaceC21252217zR meta_block_scheme_url;
    public static final InterfaceC21252217zR meta_block_toast;
    public static final InterfaceC21252217zR meta_client_block_use_scheme_url;
    public static final InterfaceC21252217zR meta_client_check_left_diamond;
    public static final InterfaceC21252217zR meta_lock_status;

    @Override // com.bytedance.tools.kcp.modelx.runtime.FlexModel, com.bytedance.kmp.gamecp.base.message.model.ITeamPlayApplyListChangeMessage
    /* synthetic */ InterfaceC21248217yn castTo(Class cls);

    @Override // com.bytedance.tools.kcp.modelx.runtime.FlexModel, com.bytedance.kmp.gamecp.base.message.model.ITeamPlayApplyListChangeMessage
    /* synthetic */ InterfaceC21248217yn castToOrNull(Class cls);

    String getBlockSchemeUrl();

    String getBlockToast();

    boolean getClientBlockUseSchemeUrl();

    boolean getClientCheckLeftDiamond();

    long getLockStatus();

    void setBlockSchemeUrl(String str);

    void setBlockToast(String str);

    void setClientBlockUseSchemeUrl(boolean z);

    void setClientCheckLeftDiamond(boolean z);

    void setLockStatus(long j);

    static {
        C21247917yk c21247917yk = new C21247917yk("lock_status", 1, C0A2Z.LIZJ, null);
        meta_lock_status = c21247917yk;
        C260360A2d c260360A2d = C260360A2d.LIZJ;
        C21247917yk c21247917yk2 = new C21247917yk("client_block_use_scheme_url", 2, c260360A2d, null);
        meta_client_block_use_scheme_url = c21247917yk2;
        C260390A2g c260390A2g = C260390A2g.LIZJ;
        C21247917yk c21247917yk3 = new C21247917yk("block_scheme_url", 3, c260390A2g, null);
        meta_block_scheme_url = c21247917yk3;
        C21247917yk c21247917yk4 = new C21247917yk("client_check_left_diamond", 4, c260360A2d, null);
        meta_client_check_left_diamond = c21247917yk4;
        C21247917yk c21247917yk5 = new C21247917yk("block_toast", 5, c260390A2g, null);
        meta_block_toast = c21247917yk5;
        int i = 0;
        InterfaceC21252217zR[] interfaceC21252217zRArr = {c21247917yk4, c21247917yk, c21247917yk5, c21247917yk2, c21247917yk3};
        AObjectS332S0100000_43 aObjectS332S0100000_43LIZIZ = C21247217yd.LIZIZ(Reflection.getOrCreateKotlinClass(GiftPreviewInfoFlexImpl.class));
        C21247617yh c21247617yh = new C21247617yh("webcast.data.GiftPreviewInfo");
        ArrayList arrayList = new ArrayList();
        ArrayList arrayList2 = new ArrayList();
        do {
            InterfaceC21252217zR interfaceC21252217zR = interfaceC21252217zRArr[i];
            if (interfaceC21252217zR instanceof C21247917yk) {
                arrayList2.add(interfaceC21252217zR);
            }
            i++;
        } while (i < 5);
        META = new C21247817yj(GiftPreviewInfoFlexImpl.class, c21247617yh, arrayList, arrayList2, aObjectS332S0100000_43LIZIZ);
        UNLOCKED = 0L;
        LOCKED_GRAY = 1L;
        LOCKED_NORMAL = 2;
    }
}

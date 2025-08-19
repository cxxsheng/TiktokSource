package X;

import com.bytedance.tools.kcp.modelx.runtime.internal.json.FlexModelTypeAdapterFactory;
import com.google.gson.annotations.JsonAdapter;

@JsonAdapter(FlexModelTypeAdapterFactory.class)
/* renamed from: X.17mR, reason: invalid class name and case insensitive filesystem */
/* loaded from: classes39.dex */
public interface InterfaceC21171617mR extends InterfaceC21248317yo<InterfaceC21171617mR> {
    public static final C21173917mo LJJLIIIIJ = C21173917mo.LIZ;

    InterfaceC21173817mn getCommonOrderOption();

    InterfaceC21177217nL getCouponOption();

    long getCustomPrice();

    InterfaceC21165717lU getDeal();

    long getDealId();

    InterfaceC21181517o2 getNoPasswordOrderOption();

    InterfaceC21178917nc getOneStepPayOptions();
}

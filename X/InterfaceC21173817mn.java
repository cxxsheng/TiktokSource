package X;

import com.bytedance.tools.kcp.modelx.runtime.internal.json.FlexModelTypeAdapterFactory;
import com.google.gson.annotations.JsonAdapter;
import java.util.Map;

@JsonAdapter(FlexModelTypeAdapterFactory.class)
/* renamed from: X.17mn, reason: invalid class name and case insensitive filesystem */
/* loaded from: classes39.dex */
public interface InterfaceC21173817mn extends InterfaceC21248317yo<InterfaceC21173817mn> {
    public static final C21174017mp LJJLIIIJ = C21174017mp.LIZ;

    Map<String, String> getBizExtra();

    Map<String, String> getDiamondBuyExtra();

    Map<String, String> getDiamondBuyQueries();

    Map<String, String> getEventProperties();
}

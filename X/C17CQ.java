package X;

import com.bytedance.tools.kcp.modelx.runtime.internal.json.FlexModelTypeAdapterFactory;
import com.google.gson.annotations.JsonAdapter;

@JsonAdapter(FlexModelTypeAdapterFactory.class)
/* renamed from: X.17CQ, reason: invalid class name */
/* loaded from: classes39.dex */
public interface C17CQ extends InterfaceC21248317yo<C17CQ> {
    public static final C17TC LLIIIILZ = C17TC.LIZ;

    int getCountThreshold();

    boolean getLog();

    long getTimeThreshold();
}

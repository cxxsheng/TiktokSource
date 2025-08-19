package X;

import com.bytedance.tools.kcp.modelx.runtime.internal.json.FlexModelTypeAdapterFactory;
import com.google.gson.annotations.JsonAdapter;

@JsonAdapter(FlexModelTypeAdapterFactory.class)
/* renamed from: X.17H5, reason: invalid class name */
/* loaded from: classes39.dex */
public interface C17H5 extends InterfaceC21248317yo<C17H5> {
    public static final C17TS LJLLLL = C17TS.LIZ;

    long getDur();

    long getFpsSampleInterval();

    long getInterval();

    long getRecoverDur();

    int getSampleCount();
}

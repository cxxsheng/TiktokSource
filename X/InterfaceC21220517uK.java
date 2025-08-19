package X;

import com.bytedance.tools.kcp.modelx.runtime.internal.json.FlexModelTypeAdapterFactory;
import com.google.gson.annotations.JsonAdapter;

@JsonAdapter(FlexModelTypeAdapterFactory.class)
/* renamed from: X.17uK, reason: invalid class name and case insensitive filesystem */
/* loaded from: classes39.dex */
public interface InterfaceC21220517uK extends InterfaceC21248317yo<InterfaceC21220517uK> {
    public static final C21220417uJ LLLLLLZ = C21220417uJ.LIZ;

    void setExpireTime(long j);

    void setExpiredDescription(String str);

    void setPropCount(int i);

    void setPropDefId(long j);

    void setPropDefType(long j);

    void setPropSubDefType(long j);

    void setRefId(String str);
}

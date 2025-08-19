package X;

import com.bytedance.ies.ugc.aweme.network.RetrofitFactory;
import com.ss.android.ugc.aweme.task.tribute.api.IPayTributeRequest;

/* renamed from: X.0feX, reason: invalid class name and case insensitive filesystem */
/* loaded from: classes19.dex */
public final class C1139620feX {
    public static final IPayTributeRequest LIZ = (IPayTributeRequest) RetrofitFactory.createIRetrofitFactorybyMonsterPlugin(false).createBuilder("https://polaris.zijieapi.com").build().create(IPayTributeRequest.class);
}

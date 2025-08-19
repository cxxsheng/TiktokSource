package X;

import com.ss.android.ugc.aweme.im.sdk.share.pipeline.factory.biz.sharecurcontent.RecommendContentParseSlice;
import com.ss.android.ugc.aweme.im.sdk.share.pipeline.factory.interfaces.AfterSendSliceFactory;
import com.ss.android.ugc.aweme.im.sdk.share.pipeline.factory.interfaces.BeforeSendSliceFactory;
import com.ss.android.ugc.aweme.im.sdk.share.pipeline.factory.interfaces.ParserSliceFactory;
import com.ss.android.ugc.aweme.im.sdk.share.pipeline.factory.interfaces.SendRespSliceFactory;
import com.ss.android.ugc.aweme.im.sdk.share.pipeline.factory.interfaces.SendSliceFactory;
import com.ss.android.ugc.aweme.im.sdk.share.pipeline.internal.dataready.WaitSharePackageDataReadySlice;
import com.ss.android.ugc.aweme.im.sdk.share.pipeline.internal.mob.GlobalBeforeSendSlice;
import com.ss.android.ugc.aweme.im.sdk.share.pipeline.internal.monitor.SendMessageLinkSlice;
import com.ss.android.ugc.aweme.im.sdk.share.pipeline.internal.send.DefaultSendMessageSlice;
import com.ss.android.ugc.aweme.im.sdk.share.pipeline.internal.wrapper.ContentWrapperSlice;
import java.util.Map;
import kotlin.TuplesKt;
import kotlin.collections.MapsKt__MapsJVMKt;
import kotlin.collections.MapsKt__MapsKt;

/* renamed from: X.02wM, reason: invalid class name and case insensitive filesystem */
/* loaded from: classes12.dex */
public final class C791902wM {
    public static final Map<Class<? extends SendSliceFactory<?>>, Integer> LIZ = MapsKt__MapsJVMKt.mapOf(TuplesKt.to(DefaultSendMessageSlice.class, -15));
    public static final Map<Class<? extends ParserSliceFactory<?>>, Integer> LIZIZ = MapsKt__MapsKt.mapOf(TuplesKt.to(WaitSharePackageDataReadySlice.class, 15), TuplesKt.to(RecommendContentParseSlice.class, 13), TuplesKt.to(ContentWrapperSlice.class, 12));
    public static final Map<Class<? extends BeforeSendSliceFactory<?>>, Integer> LIZJ = MapsKt__MapsKt.mapOf(TuplesKt.to(GlobalBeforeSendSlice.class, 15), TuplesKt.to(SendMessageLinkSlice.class, -15));
    public static final Map<Class<? extends AfterSendSliceFactory<?>>, Integer> LIZLLL = MapsKt__MapsKt.emptyMap();
    public static final Map<Class<? extends SendRespSliceFactory>, Integer> LJ = MapsKt__MapsKt.emptyMap();
}

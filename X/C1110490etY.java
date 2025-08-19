package X;

import com.bytedance.memoryx.StringBuilderCache;
import com.ss.android.agilelogger.ALog;
import com.ss.android.ugc.aweme.feed.alien_card.template.AlienCardTemplateManager;
import com.ss.android.ugc.aweme.feed.model.Aweme;
import java.util.List;
import java.util.concurrent.ConcurrentHashMap;
import java.util.concurrent.ConcurrentMap;
import kotlin.jvm.internal.Intrinsics;
import org.json.JSONException;

/* renamed from: X.0etY, reason: invalid class name and case insensitive filesystem */
/* loaded from: classes19.dex */
public final class C1110490etY {
    public final String LIZ;

    public C1110490etY(String businessId) {
        Intrinsics.checkNotNullParameter(businessId, "businessId");
        this.LIZ = businessId;
    }

    public final void LIZ(final C1110350etK sceneInfo, C1110280etD listener) throws JSONException {
        final C03OO c03oo;
        Aweme aweme;
        Intrinsics.checkNotNullParameter(sceneInfo, "sceneInfo");
        Intrinsics.checkNotNullParameter(listener, "listener");
        ConcurrentMap concurrentMap = (ConcurrentMap) ((ConcurrentHashMap) C03ON.LIZ).get(this.LIZ);
        if (concurrentMap != null) {
            c03oo = (C03OO) concurrentMap.get(sceneInfo.LIZLLL.LIZ);
            if (c03oo != null && c03oo.LIZ != null && c03oo.LIZIZ != null) {
                InterfaceC1659530tB6 interfaceC1659530tB6 = c03oo.LIZ;
                Intrinsics.checkNotNull(interfaceC1659530tB6);
                StringBuilder sb = StringBuilderCache.get();
                sb.append("DesktopAppAlienCardRequestMethod_");
                sb.append(interfaceC1659530tB6.getFeedParamP().getEventType());
                sb.append('_');
                sb.append(this.LIZ);
                final String strRelease = StringBuilderCache.release(sb);
                int currentPosition = interfaceC1659530tB6.feedDataContext().getCurrentPosition();
                List<? extends Aweme> list = c03oo.LIZIZ;
                if (list != null) {
                    aweme = list.get(0);
                } else {
                    aweme = null;
                }
                c03oo.LIZJ = listener;
                if (aweme == null) {
                    listener.onFailed("aweme is null");
                    return;
                }
                c03oo.LIZIZ = null;
                AlienCardTemplateManager.LIZ.LJIJI(this.LIZ, aweme, currentPosition + 1, interfaceC1659530tB6, new InterfaceC1676680tcl() { // from class: X.0etZ
                    @Override // X.InterfaceC1676680tcl
                    public final void LIZ(C1030540cob result) {
                        Intrinsics.checkNotNullParameter(result, "result");
                        String str = strRelease;
                        StringBuilder sb2 = StringBuilderCache.get();
                        sb2.append("insertCard onSuccess() called with: businessId = ");
                        sb2.append(this.LIZ);
                        sb2.append(",sceneName = ");
                        sb2.append(sceneInfo.LIZLLL.LIZ);
                        sb2.append(", CardInsertResult = [state:");
                        sb2.append(result.LIZ);
                        sb2.append(",msg:");
                        sb2.append(result.LIZIZ);
                        sb2.append(",response:");
                        sb2.append(result.LIZJ);
                        sb2.append(']');
                        ALog.i(str, StringBuilderCache.release(sb2));
                    }

                    @Override // X.InterfaceC1676680tcl
                    public final void LJIIIIZZ(C1030540cob result) {
                        Intrinsics.checkNotNullParameter(result, "result");
                        String str = strRelease;
                        StringBuilder sb2 = StringBuilderCache.get();
                        sb2.append("insertCard onFailure() called with: businessId = ");
                        sb2.append(this.LIZ);
                        sb2.append(",sceneName = ");
                        sb2.append(sceneInfo.LIZLLL.LIZ);
                        sb2.append(", CardInsertResult = [state:");
                        sb2.append(result.LIZ);
                        sb2.append(",msg:");
                        sb2.append(result.LIZIZ);
                        sb2.append(",response:");
                        sb2.append(result.LIZJ);
                        sb2.append(']');
                        ALog.i(str, StringBuilderCache.release(sb2));
                        InterfaceC1110690ets interfaceC1110690ets = c03oo.LIZJ;
                        if (interfaceC1110690ets != null) {
                            interfaceC1110690ets.onFailed("insert card failure");
                        }
                    }
                }, null);
                return;
            }
        } else {
            c03oo = null;
        }
        StringBuilder sb2 = StringBuilderCache.get();
        sb2.append("DesktopAppAlienCardInsertCardMethod_");
        sb2.append(this.LIZ);
        String strRelease2 = StringBuilderCache.release(sb2);
        StringBuilder sb3 = StringBuilderCache.get();
        sb3.append("insertCard(): sceneName = ");
        sb3.append(sceneInfo.LIZLLL.LIZ);
        sb3.append(", fetchCardItem is ");
        sb3.append(c03oo);
        ALog.e(strRelease2, StringBuilderCache.release(sb3));
    }
}

package X;

import com.bytedance.android.gamecp.base.core.service.depend.IGameCloudGameStatusListener;
import com.bytedance.gamecp.cloudgame_impl.model.LiveCloudGameState;
import com.bytedance.memoryx.StringBuilderCache;
import java.util.Collection;
import java.util.Iterator;
import java.util.concurrent.ConcurrentHashMap;
import kotlin.jvm.internal.Intrinsics;

/* renamed from: X.124V, reason: invalid class name */
/* loaded from: classes35.dex */
public final class C124V {
    public boolean LIZJ;
    public final String LIZ = "CGStateDispatcherV2";
    public final ConcurrentHashMap<String, IGameCloudGameStatusListener> LIZIZ = new ConcurrentHashMap<>();
    public LiveCloudGameState LIZLLL = LiveCloudGameState.INITIALIZE;

    public final void LIZ() {
        Collection<IGameCloudGameStatusListener> collectionValues = this.LIZIZ.values();
        Intrinsics.checkNotNullExpressionValue(collectionValues, "<get-values>(...)");
        Iterator<T> it = collectionValues.iterator();
        while (it.hasNext()) {
            ((IGameCloudGameStatusListener) it.next()).LIZ();
        }
    }

    public final void LIZIZ(LiveCloudGameState liveCloudGameState) {
        this.LIZLLL = liveCloudGameState;
        String str = this.LIZ;
        StringBuilder sb = StringBuilderCache.get();
        sb.append("transferState into ");
        sb.append(liveCloudGameState);
        C1EWE.LIZIZ(4, str, StringBuilderCache.release(sb));
    }

    public final void LIZJ(LiveCloudGameState liveCloudGameState) {
        LiveCloudGameState liveCloudGameState2 = this.LIZLLL;
        int[] iArr = C197427126c.LIZ;
        switch (iArr[liveCloudGameState2.ordinal()]) {
            case 1:
                int i = iArr[liveCloudGameState.ordinal()];
                if (i != 2 && i != 7) {
                    String str = this.LIZ;
                    StringBuilder sb = StringBuilderCache.get();
                    sb.append("Initialize transfer error ");
                    sb.append(liveCloudGameState);
                    C1EWE.LIZIZ(4, str, StringBuilderCache.release(sb));
                    break;
                } else {
                    LIZIZ(liveCloudGameState);
                    break;
                }
            case 2:
                int i2 = iArr[liveCloudGameState.ordinal()];
                if (i2 != 3) {
                    if (i2 != 4) {
                        if (i2 != 7) {
                            String str2 = this.LIZ;
                            StringBuilder sb2 = StringBuilderCache.get();
                            sb2.append("Init transfer error ");
                            sb2.append(liveCloudGameState);
                            C1EWE.LIZIZ(4, str2, StringBuilderCache.release(sb2));
                            break;
                        }
                    } else {
                        if (!this.LIZJ) {
                            Collection<IGameCloudGameStatusListener> collectionValues = this.LIZIZ.values();
                            Intrinsics.checkNotNullExpressionValue(collectionValues, "<get-values>(...)");
                            Iterator<T> it = collectionValues.iterator();
                            while (it.hasNext()) {
                                ((IGameCloudGameStatusListener) it.next()).onGameOpenSuc();
                            }
                            this.LIZJ = true;
                        }
                        LIZIZ(liveCloudGameState);
                        break;
                    }
                }
                LIZIZ(liveCloudGameState);
                break;
            case 3:
                int i3 = iArr[liveCloudGameState.ordinal()];
                if (i3 != 2 && i3 != 7) {
                    String str3 = this.LIZ;
                    StringBuilder sb3 = StringBuilderCache.get();
                    sb3.append("InitFail transfer error ");
                    sb3.append(liveCloudGameState);
                    C1EWE.LIZIZ(4, str3, StringBuilderCache.release(sb3));
                    break;
                } else {
                    LIZIZ(liveCloudGameState);
                    break;
                }
            case 4:
                int i4 = iArr[liveCloudGameState.ordinal()];
                if (i4 != 5 && i4 != 6 && i4 != 7) {
                    String str4 = this.LIZ;
                    StringBuilder sb4 = StringBuilderCache.get();
                    sb4.append("Start transfer error ");
                    sb4.append(liveCloudGameState);
                    C1EWE.LIZIZ(4, str4, StringBuilderCache.release(sb4));
                    break;
                } else {
                    LIZIZ(liveCloudGameState);
                    break;
                }
                break;
            case 5:
                int i5 = iArr[liveCloudGameState.ordinal()];
                if (i5 != 2 && i5 != 7) {
                    String str5 = this.LIZ;
                    StringBuilder sb5 = StringBuilderCache.get();
                    sb5.append("StartSuc transfer error ");
                    sb5.append(liveCloudGameState);
                    C1EWE.LIZIZ(4, str5, StringBuilderCache.release(sb5));
                    break;
                } else {
                    LIZIZ(liveCloudGameState);
                    break;
                }
            case 6:
                int i6 = iArr[liveCloudGameState.ordinal()];
                if (i6 != 2 && i6 != 4 && i6 != 7) {
                    String str6 = this.LIZ;
                    StringBuilder sb6 = StringBuilderCache.get();
                    sb6.append("StartFail transfer error ");
                    sb6.append(liveCloudGameState);
                    C1EWE.LIZIZ(4, str6, StringBuilderCache.release(sb6));
                    break;
                } else {
                    LIZIZ(liveCloudGameState);
                    break;
                }
            case 7:
                String str7 = this.LIZ;
                StringBuilder sb7 = StringBuilderCache.get();
                sb7.append("GameClose transfer error ");
                sb7.append(liveCloudGameState);
                C1EWE.LIZIZ(4, str7, StringBuilderCache.release(sb7));
                break;
            default:
                String str8 = this.LIZ;
                StringBuilder sb8 = StringBuilderCache.get();
                sb8.append(" error state ");
                sb8.append(this.LIZLLL);
                sb8.append(" -> ");
                sb8.append(liveCloudGameState);
                C1EWE.LIZIZ(4, str8, StringBuilderCache.release(sb8));
                break;
        }
    }
}

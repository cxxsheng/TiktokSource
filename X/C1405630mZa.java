package X;

import com.bytedance.ies.ezdatanode.state.DataNodeState;
import com.bytedance.memoryx.StringBuilderCache;
import com.ss.android.ugc.aweme.framework.analysis.CrashlyticsWrapper;
import kotlin.jvm.internal.Intrinsics;

/* renamed from: X.0mZa, reason: invalid class name and case insensitive filesystem */
/* loaded from: classes24.dex */
public class C1405630mZa<T> implements InterfaceC1405660mZd<T> {
    @Override // X.InterfaceC1405900ma1
    public final boolean LIZJ() {
        return true;
    }

    @Override // X.InterfaceC1405660mZd
    public void LJFF(String tag, C1405620mZZ monitorInfo) {
        Intrinsics.checkNotNullParameter(tag, "tag");
        Intrinsics.checkNotNullParameter(monitorInfo, "monitorInfo");
        StringBuilder sb = StringBuilderCache.get();
        sb.append("DataNode[");
        sb.append(tag);
        sb.append("] fetch data monitor: Result: ");
        sb.append(monitorInfo.LIZJ);
        sb.append(" \n\r trigger millis: ");
        sb.append(monitorInfo.LIZ);
        sb.append(", cost: ");
        sb.append(monitorInfo.LIZIZ);
        CrashlyticsWrapper.log(4, "EzDataNode", StringBuilderCache.release(sb));
    }

    /* JADX WARN: Multi-variable type inference failed */
    @Override // X.InterfaceC1405900ma1
    public void LJI(String tag, C1405640mZb dataChangeResult) {
        Intrinsics.checkNotNullParameter(tag, "tag");
        Intrinsics.checkNotNullParameter(dataChangeResult, "dataChangeResult");
        if (dataChangeResult instanceof InterfaceC1405680mZf) {
            StringBuilder sb = StringBuilderCache.get();
            sb.append("DataNode[");
            sb.append(tag);
            sb.append("] detect data change \n\r by reason: ");
            sb.append(dataChangeResult.getReason());
            sb.append(" \n\r upstream node tag: ");
            InterfaceC1405680mZf interfaceC1405680mZf = (InterfaceC1405680mZf) dataChangeResult;
            sb.append(interfaceC1405680mZf.LIZJ());
            sb.append(" \n\r source node tag: ");
            sb.append(interfaceC1405680mZf.LIZIZ());
            sb.append(" \n\r data: ");
            sb.append(dataChangeResult.LIZJ);
            CrashlyticsWrapper.log(4, "EzDataNode", StringBuilderCache.release(sb));
            return;
        }
        StringBuilder sb2 = StringBuilderCache.get();
        sb2.append("DataNode[");
        sb2.append(tag);
        sb2.append("] detect data change \n\r by reason: ");
        sb2.append(dataChangeResult.getReason());
        sb2.append(" \n\r data: ");
        sb2.append(dataChangeResult.LIZJ);
        CrashlyticsWrapper.log(4, "EzDataNode", StringBuilderCache.release(sb2));
    }

    /* JADX WARN: Multi-variable type inference failed */
    @Override // X.InterfaceC1405900ma1
    public void LJIIJ(String tag, C1405940ma5 dataChangeException) {
        Intrinsics.checkNotNullParameter(tag, "tag");
        Intrinsics.checkNotNullParameter(dataChangeException, "dataChangeException");
        if (dataChangeException instanceof InterfaceC1405680mZf) {
            StringBuilder sb = StringBuilderCache.get();
            sb.append("DataNode[");
            sb.append(tag);
            sb.append("] detect data change \n\r by reason: ");
            sb.append(dataChangeException.getReason());
            sb.append(" \n\r upstream node tag: ");
            InterfaceC1405680mZf interfaceC1405680mZf = (InterfaceC1405680mZf) dataChangeException;
            sb.append(interfaceC1405680mZf.LIZJ());
            sb.append(" \n\r source node tag: ");
            sb.append(interfaceC1405680mZf.LIZIZ());
            sb.append(" \n\r cause exception: ");
            sb.append(dataChangeException.getException());
            CrashlyticsWrapper.log(4, "EzDataNode", StringBuilderCache.release(sb));
            return;
        }
        StringBuilder sb2 = StringBuilderCache.get();
        sb2.append("DataNode[");
        sb2.append(tag);
        sb2.append("] detect data exception \n\r by reason: ");
        sb2.append(dataChangeException.getReason());
        sb2.append(" \n\r cause exception: ");
        sb2.append(dataChangeException.getException());
        CrashlyticsWrapper.log(4, "EzDataNode", StringBuilderCache.release(sb2));
    }

    @Override // X.InterfaceC1406050maG
    public final void LIZ(String tag, DataNodeState prevState, DataNodeState curState) {
        Intrinsics.checkNotNullParameter(tag, "tag");
        Intrinsics.checkNotNullParameter(prevState, "prevState");
        Intrinsics.checkNotNullParameter(curState, "curState");
        StringBuilder sb = StringBuilderCache.get();
        sb.append("DataNode[");
        sb.append(tag);
        sb.append("] detect state change \n\r state change from: ");
        sb.append(prevState);
        sb.append(" to ");
        sb.append(curState);
        CrashlyticsWrapper.log(4, "EzDataNode", StringBuilderCache.release(sb));
    }
}

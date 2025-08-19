package com.bytedance.android.ec.core.event.eventdumper;

import com.bytedance.android.ec.core.event.eventdumper.model.DumpedEventKey;
import com.bytedance.android.ec.core.event.eventdumper.model.DumpedEventParam;
import java.util.Map;

/* loaded from: classes53.dex */
public interface IDumpedEvent {
    Map<DumpedEventKey, DumpedEventParam> getDumpedDumpedEventParams();

    int getEventClassVersion();

    String getEventName();
}

package com.bytedance.android.ec.core.event;

import X.C330200CqF;
import X.C330210CqG;
import X.C342450DNw;
import X.InterfaceC330220CqH;
import X.InterfaceC342440DNv;
import Y.ACallableS17S1200000_7;
import com.bytedance.android.btm.api.model.PageFinder;
import com.bytedance.android.ec.core.event.eventdumper.ECEventDumper;
import com.bytedance.android.ec.core.event.eventdumper.EventKey;
import com.bytedance.android.ec.core.event.eventdumper.model.DumpedEventKey;
import com.bytedance.android.ec.core.event.eventdumper.model.DumpedEventParam;
import io.reactivex.Single;
import io.reactivex.schedulers.Schedulers;
import java.io.Serializable;
import java.lang.annotation.Annotation;
import java.lang.reflect.Field;
import java.util.ArrayList;
import java.util.HashMap;
import java.util.Iterator;
import java.util.Map;
import kotlin.jvm.internal.ArrayIteratorKt;
import kotlin.jvm.internal.Intrinsics;

/* loaded from: classes53.dex */
public abstract class BaseMetricsEvent2 extends BaseMetricsEvent implements Serializable {
    public static final C342450DNw Companion = new Object() { // from class: X.0DNw
    };
    public static final HashMap<Class<?>, HashMap<String, Field>> classFieldMap = new HashMap<>();
    public static final HashMap<Class<?>, ArrayList<String>> declaredKeyMap = new HashMap<>();
    public HashMap<String, Class<? extends BaseEventContext>> contextMap;
    public ArrayList<BaseEventContext> eventContexts;
    public final String eventName;

    @Override // com.bytedance.android.ec.core.event.BaseMetricsEvent
    public void buildParams() {
    }

    @Override // com.bytedance.android.ec.core.event.BaseMetricsEvent, com.bytedance.android.ec.core.event.eventdumper.IDumpedEvent
    public int getEventClassVersion() {
        return 2;
    }

    @Override // com.bytedance.android.ec.core.event.BaseMetricsEvent, com.bytedance.android.ec.core.event.eventdumper.IDumpedEvent
    public String getEventName() {
        return this.eventName;
    }

    @Override // com.bytedance.android.ec.core.event.BaseMetricsEvent, com.bytedance.android.ec.core.event.eventdumper.IDumpedEvent
    public Map<DumpedEventKey, DumpedEventParam> getDumpedDumpedEventParams() {
        boolean zContains;
        HashMap map = new HashMap();
        for (Map.Entry<String, String> entry : m260getParams().entrySet()) {
            String key = entry.getKey();
            String value = entry.getValue();
            ArrayList<String> arrayList = declaredKeyMap.get(getClass());
            boolean z = false;
            if (arrayList != null) {
                zContains = arrayList.contains(key);
            } else {
                zContains = false;
            }
            if (this.contextMap.get(key) != null) {
                z = true;
            }
            map.put(new DumpedEventKey(key, zContains), new DumpedEventParam(value, z, null));
        }
        return map;
    }

    /* JADX WARN: Multi-variable type inference failed */
    public final void addReflectionParams$ec_core_release() throws IllegalAccessException, SecurityException, IllegalArgumentException {
        Object value;
        String string;
        this.contextMap.clear();
        HashMap<Class<?>, HashMap<String, Field>> map = classFieldMap;
        HashMap<String, Field> map2 = map.get(getClass());
        if (map2 == null) {
            map2 = new HashMap<>();
            map.put(getClass(), map2);
            ArrayList<String> arrayList = new ArrayList<>();
            declaredKeyMap.put(getClass(), arrayList);
            LIZ(map2, arrayList, getClass());
        }
        for (Map.Entry<String, Field> entry : map2.entrySet()) {
            String key = entry.getKey();
            Object obj = entry.getValue().get(this);
            if (obj != null && (string = obj.toString()) != null) {
                InterfaceC330220CqH.LIZ.getClass();
                appendParam(key, string, C330200CqF.LIZIZ);
            } else {
                Iterator<BaseEventContext> it = this.eventContexts.iterator();
                Intrinsics.checkNotNullExpressionValue(it, "iterator(...)");
                String string2 = null;
                while (true) {
                    if (!it.hasNext()) {
                        break;
                    }
                    BaseEventContext next = it.next();
                    Intrinsics.checkNotNullExpressionValue(next, "next(...)");
                    BaseEventContext baseEventContext = next;
                    InterfaceC342440DNv interfaceC342440DNv = baseEventContext.getParamsMap().get(key);
                    if (interfaceC342440DNv != null && (value = interfaceC342440DNv.getValue()) != null) {
                        string2 = value.toString();
                        if (string2 != null) {
                            this.contextMap.put(key, baseEventContext.getClass());
                            break;
                        }
                    } else {
                        string2 = null;
                    }
                }
                InterfaceC330220CqH.LIZ.getClass();
                appendParam(key, string2, C330200CqF.LIZIZ);
            }
        }
    }

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public BaseMetricsEvent2(String eventName) {
        super(eventName);
        Intrinsics.checkNotNullParameter(eventName, "eventName");
        this.eventName = eventName;
        this.eventContexts = new ArrayList<>();
        this.contextMap = new HashMap<>();
    }

    public final BaseMetricsEvent2 with(BaseEventContext... eventContexts) {
        Intrinsics.checkNotNullParameter(eventContexts, "eventContexts");
        for (BaseEventContext baseEventContext : eventContexts) {
            if (baseEventContext != null) {
                this.eventContexts.add(baseEventContext);
            }
        }
        return this;
    }

    @Override // com.bytedance.android.ec.core.event.BaseMetricsEvent, X.InterfaceC322330CdY
    public void post(PageFinder pageFinder, String str) throws IllegalAccessException, SecurityException, IllegalArgumentException {
        addReflectionParams$ec_core_release();
        InterfaceC330220CqH.LIZ.getClass();
        C330210CqG c330210CqG = C330200CqF.LIZIZ;
        appendParam("data_type", "commerce_data", c330210CqG);
        appendParam("EVENT_ORIGIN_FEATURE", "TEMAI", c330210CqG);
        buildParams();
        Iterator<BaseEventContext> it = this.eventContexts.iterator();
        while (it.hasNext()) {
            appendParam(it.next().getExtraParams());
        }
        getParams().putAll(getExtraParams());
        Single.fromCallable(new ACallableS17S1200000_7(pageFinder, str, this, 0)).subscribeOn(Schedulers.io()).subscribe();
        ECEventDumper.Companion.hookHere(this);
        this.eventContexts.clear();
    }

    public static void LIZ(HashMap map, ArrayList arrayList, Class cls) throws SecurityException {
        if (!Intrinsics.areEqual(cls, BaseMetricsEvent2.class)) {
            Field[] declaredFields = cls.getDeclaredFields();
            Intrinsics.checkNotNullExpressionValue(declaredFields, "getDeclaredFields(...)");
            for (Field field : declaredFields) {
                Iterator it = ArrayIteratorKt.iterator(field.getDeclaredAnnotations());
                while (it.hasNext()) {
                    Annotation annotation = (Annotation) it.next();
                    if (annotation instanceof EventKey) {
                        field.setAccessible(true);
                        EventKey eventKey = (EventKey) annotation;
                        map.put(eventKey.value(), field);
                        arrayList.add(eventKey.value());
                    }
                }
            }
            Class superclass = cls.getSuperclass();
            if (superclass != null) {
                LIZ(map, arrayList, superclass);
            }
        }
    }
}

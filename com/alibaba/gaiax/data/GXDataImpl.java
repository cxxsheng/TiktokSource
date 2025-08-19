package com.alibaba.gaiax.data;

import android.content.Context;
import com.alibaba.gaiax.GXRegisterCenter;
import com.alibaba.gaiax.api.GXRegisterCenterApi;
import com.alibaba.gaiax.data.GXDataImpl;
import com.alibaba.gaiax.template.GXTemplate;
import com.alibaba.gaiax.template.GXTemplateInfo;
import com.alibaba.gaiax.template.GXTemplateItem;
import com.bytedance.memoryx.StringBuilderCache;
import java.util.ArrayList;
import java.util.Comparator;
import java.util.Iterator;
import java.util.List;
import java.util.PriorityQueue;
import kotlin.Lazy;
import kotlin.LazyKt__LazyJVMKt;
import kotlin.jvm.internal.ALambdaS880S0100000_49;
import kotlin.jvm.internal.Intrinsics;

/* loaded from: classes46.dex */
public final class GXDataImpl {
    public final Context context;
    public final Lazy templateInfoSource$delegate;
    public final Lazy templateSource$delegate;

    /* loaded from: classes47.dex */
    public static final class GXTemplateInfoSource implements GXRegisterCenter.GXIExtensionTemplateInfoSource {
        public final Context context;
        public final PriorityQueue<Value> dataSource;
        public final List<Value> dataSourceSorted;

        public static final class Value {
            public final int priority;
            public final GXRegisterCenter.GXIExtensionTemplateInfoSource source;

            public final Value copy(int i, GXRegisterCenter.GXIExtensionTemplateInfoSource source) {
                Intrinsics.checkNotNullParameter(source, "source");
                return new Value(i, source);
            }

            public String toString() {
                StringBuilder sb = StringBuilderCache.get();
                sb.append("Value(priority=");
                sb.append(this.priority);
                sb.append(", source=");
                sb.append(this.source);
                sb.append(")");
                return StringBuilderCache.release(sb);
            }

            public final int getPriority() {
                return this.priority;
            }

            public final GXRegisterCenter.GXIExtensionTemplateInfoSource getSource() {
                return this.source;
            }

            public int hashCode() {
                return this.priority;
            }

            public boolean equals(Object obj) {
                Class<?> cls;
                if (this == obj) {
                    return true;
                }
                if (obj != null) {
                    cls = obj.getClass();
                } else {
                    cls = null;
                }
                if (!Intrinsics.areEqual(Value.class, cls)) {
                    return false;
                }
                if (obj != null) {
                    if (this.priority == ((Value) obj).priority) {
                        return true;
                    }
                    return false;
                }
                throw new NullPointerException("null cannot be cast to non-null type com.alibaba.gaiax.data.GXDataImpl.GXTemplateInfoSource.Value");
            }

            public Value(int i, GXRegisterCenter.GXIExtensionTemplateInfoSource source) {
                Intrinsics.checkNotNullParameter(source, "source");
                this.priority = i;
                this.source = source;
            }
        }

        public final Context getContext() {
            return this.context;
        }

        public final void reset() {
            this.dataSource.clear();
            this.dataSourceSorted.clear();
        }

        public GXTemplateInfoSource(Context context) {
            Intrinsics.checkNotNullParameter(context, "context");
            this.context = context;
            this.dataSource = new PriorityQueue<>(11, new Comparator<Value>() { // from class: com.alibaba.gaiax.data.GXDataImpl$GXTemplateInfoSource$dataSource$1
                @Override // java.util.Comparator
                public final int compare(GXDataImpl.GXTemplateInfoSource.Value value, GXDataImpl.GXTemplateInfoSource.Value value2) {
                    int priority;
                    int priority2 = 0;
                    if (value2 != null) {
                        priority = value2.getPriority();
                    } else {
                        priority = 0;
                    }
                    if (value != null) {
                        priority2 = value.getPriority();
                    }
                    return priority - priority2;
                }
            });
            this.dataSourceSorted = new ArrayList();
        }

        @Override // com.alibaba.gaiax.GXRegisterCenter.GXIExtensionTemplateInfoSource
        public GXTemplateInfo getTemplateInfo(GXTemplateItem gxTemplateItem) {
            Intrinsics.checkNotNullParameter(gxTemplateItem, "gxTemplateItem");
            Iterator<T> it = this.dataSourceSorted.iterator();
            while (it.hasNext()) {
                GXTemplateInfo templateInfo = ((Value) it.next()).getSource().getTemplateInfo(gxTemplateItem);
                if (templateInfo != null) {
                    return templateInfo;
                }
            }
            StringBuilder sb = StringBuilderCache.get();
            sb.append("Not found target gxTemplateInfo, templateItem = ");
            sb.append(gxTemplateItem);
            throw new IllegalArgumentException(StringBuilderCache.release(sb));
        }

        /* JADX WARN: Multi-variable type inference failed */
        public final void registerByPriority(GXRegisterCenter.GXIExtensionTemplateInfoSource source, int i) {
            Intrinsics.checkNotNullParameter(source, "source");
            Iterator<Value> it = this.dataSource.iterator();
            Value value = null;
            while (it.hasNext()) {
                Value next = it.next();
                if (next.getPriority() == i) {
                    value = next;
                }
            }
            this.dataSource.remove(value);
            this.dataSource.add(new Value(i, source));
            PriorityQueue priorityQueue = new PriorityQueue(11, new Comparator<Value>() { // from class: com.alibaba.gaiax.data.GXDataImpl$GXTemplateInfoSource$registerByPriority$dataSource$1
                @Override // java.util.Comparator
                public final int compare(GXDataImpl.GXTemplateInfoSource.Value value2, GXDataImpl.GXTemplateInfoSource.Value value3) {
                    int priority;
                    int priority2 = 0;
                    if (value3 != null) {
                        priority = value3.getPriority();
                    } else {
                        priority = 0;
                    }
                    if (value2 != null) {
                        priority2 = value2.getPriority();
                    }
                    return priority - priority2;
                }
            });
            priorityQueue.addAll(this.dataSource);
            this.dataSourceSorted.clear();
            while (!priorityQueue.isEmpty()) {
                List<Value> list = this.dataSourceSorted;
                Object objPoll = priorityQueue.poll();
                Intrinsics.checkNotNullExpressionValue(objPoll, "dataSource.poll()");
                list.add(objPoll);
            }
        }
    }

    /* loaded from: classes47.dex */
    public static final class GXTemplateSource implements GXRegisterCenterApi.GXIExtensionTemplateSource {
        public final Context context;
        public final PriorityQueue<Value> dataSource;
        public final List<Value> dataSourceSorted;

        public static final class Value {
            public final int priority;
            public final GXRegisterCenterApi.GXIExtensionTemplateSource source;

            public final Value copy(int i, GXRegisterCenterApi.GXIExtensionTemplateSource source) {
                Intrinsics.checkNotNullParameter(source, "source");
                return new Value(i, source);
            }

            public String toString() {
                StringBuilder sb = StringBuilderCache.get();
                sb.append("Value(priority=");
                sb.append(this.priority);
                sb.append(", source=");
                sb.append(this.source);
                sb.append(")");
                return StringBuilderCache.release(sb);
            }

            public final int getPriority() {
                return this.priority;
            }

            public final GXRegisterCenterApi.GXIExtensionTemplateSource getSource() {
                return this.source;
            }

            public int hashCode() {
                return this.priority;
            }

            public boolean equals(Object obj) {
                Class<?> cls;
                if (this == obj) {
                    return true;
                }
                if (obj != null) {
                    cls = obj.getClass();
                } else {
                    cls = null;
                }
                if (!Intrinsics.areEqual(Value.class, cls)) {
                    return false;
                }
                if (obj != null) {
                    if (this.priority == ((Value) obj).priority) {
                        return true;
                    }
                    return false;
                }
                throw new NullPointerException("null cannot be cast to non-null type com.alibaba.gaiax.data.GXDataImpl.GXTemplateSource.Value");
            }

            public Value(int i, GXRegisterCenterApi.GXIExtensionTemplateSource source) {
                Intrinsics.checkNotNullParameter(source, "source");
                this.priority = i;
                this.source = source;
            }
        }

        public final Context getContext() {
            return this.context;
        }

        public final void reset() {
            this.dataSource.clear();
            this.dataSourceSorted.clear();
        }

        public GXTemplateSource(Context context) {
            Intrinsics.checkNotNullParameter(context, "context");
            this.context = context;
            this.dataSource = new PriorityQueue<>(11, new Comparator<Value>() { // from class: com.alibaba.gaiax.data.GXDataImpl$GXTemplateSource$dataSource$1
                @Override // java.util.Comparator
                public final int compare(GXDataImpl.GXTemplateSource.Value value, GXDataImpl.GXTemplateSource.Value value2) {
                    int priority;
                    int priority2 = 0;
                    if (value2 != null) {
                        priority = value2.getPriority();
                    } else {
                        priority = 0;
                    }
                    if (value != null) {
                        priority2 = value.getPriority();
                    }
                    return priority - priority2;
                }
            });
            this.dataSourceSorted = new ArrayList();
        }

        @Override // com.alibaba.gaiax.api.GXRegisterCenterApi.GXIExtensionTemplateSource
        public GXTemplate getTemplate(GXTemplateItem gxTemplateItem) {
            Intrinsics.checkNotNullParameter(gxTemplateItem, "gxTemplateItem");
            Iterator<T> it = this.dataSourceSorted.iterator();
            while (it.hasNext()) {
                GXTemplate template = ((Value) it.next()).getSource().getTemplate(gxTemplateItem);
                if (template != null) {
                    return template;
                }
            }
            StringBuilder sb = StringBuilderCache.get();
            sb.append("Not found target gxTemplate, templateItem = ");
            sb.append(gxTemplateItem);
            throw new IllegalArgumentException(StringBuilderCache.release(sb));
        }

        /* JADX WARN: Multi-variable type inference failed */
        public final void registerByPriority(GXRegisterCenterApi.GXIExtensionTemplateSource source, int i) {
            Intrinsics.checkNotNullParameter(source, "source");
            Iterator<Value> it = this.dataSource.iterator();
            Value value = null;
            while (it.hasNext()) {
                Value next = it.next();
                if (next.getPriority() == i) {
                    value = next;
                }
            }
            this.dataSource.remove(value);
            this.dataSource.add(new Value(i, source));
            PriorityQueue priorityQueue = new PriorityQueue(11, new Comparator<Value>() { // from class: com.alibaba.gaiax.data.GXDataImpl$GXTemplateSource$registerByPriority$dataSource$1
                @Override // java.util.Comparator
                public final int compare(GXDataImpl.GXTemplateSource.Value value2, GXDataImpl.GXTemplateSource.Value value3) {
                    int priority;
                    int priority2 = 0;
                    if (value3 != null) {
                        priority = value3.getPriority();
                    } else {
                        priority = 0;
                    }
                    if (value2 != null) {
                        priority2 = value2.getPriority();
                    }
                    return priority - priority2;
                }
            });
            priorityQueue.addAll(this.dataSource);
            this.dataSourceSorted.clear();
            while (!priorityQueue.isEmpty()) {
                List<Value> list = this.dataSourceSorted;
                Object objPoll = priorityQueue.poll();
                Intrinsics.checkNotNullExpressionValue(objPoll, "dataSource.poll()");
                list.add(objPoll);
            }
        }
    }

    public final GXTemplateInfoSource getTemplateInfoSource() {
        return (GXTemplateInfoSource) this.templateInfoSource$delegate.getValue();
    }

    public final GXTemplateSource getTemplateSource() {
        return (GXTemplateSource) this.templateSource$delegate.getValue();
    }

    public final Context getContext() {
        return this.context;
    }

    public final GXTemplateInfo getTemplateInfo(GXTemplateItem templateItem) {
        Intrinsics.checkNotNullParameter(templateItem, "templateItem");
        GXRegisterCenterApi.GXIExtensionBizMap extensionBizMap$GaiaX = GXRegisterCenter.Companion.getInstance().getExtensionBizMap$GaiaX();
        if (extensionBizMap$GaiaX != null) {
            extensionBizMap$GaiaX.convert(templateItem);
        }
        return getTemplateInfoSource().getTemplateInfo(templateItem);
    }

    public GXDataImpl(Context context) {
        Intrinsics.checkNotNullParameter(context, "context");
        this.context = context;
        this.templateInfoSource$delegate = LazyKt__LazyJVMKt.lazy(new ALambdaS880S0100000_49(this, 1));
        this.templateSource$delegate = LazyKt__LazyJVMKt.lazy(new ALambdaS880S0100000_49(this, 2));
    }
}

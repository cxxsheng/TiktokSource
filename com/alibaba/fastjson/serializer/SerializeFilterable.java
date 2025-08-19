package com.alibaba.fastjson.serializer;

import java.util.ArrayList;
import java.util.Iterator;
import java.util.List;

/* loaded from: classes49.dex */
public abstract class SerializeFilterable {
    public List<AfterFilter> afterFilters;
    public List<BeforeFilter> beforeFilters;
    public List<ContextValueFilter> contextValueFilters;
    public List<LabelFilter> labelFilters;
    public List<NameFilter> nameFilters;
    public List<PropertyFilter> propertyFilters;
    public List<PropertyPreFilter> propertyPreFilters;
    public List<ValueFilter> valueFilters;
    public boolean writeDirect = true;

    public List<AfterFilter> getAfterFilters() {
        if (this.afterFilters == null) {
            this.afterFilters = new ArrayList();
            this.writeDirect = false;
        }
        return this.afterFilters;
    }

    public List<BeforeFilter> getBeforeFilters() {
        if (this.beforeFilters == null) {
            this.beforeFilters = new ArrayList();
            this.writeDirect = false;
        }
        return this.beforeFilters;
    }

    public List<ContextValueFilter> getContextValueFilters() {
        if (this.contextValueFilters == null) {
            this.contextValueFilters = new ArrayList();
            this.writeDirect = false;
        }
        return this.contextValueFilters;
    }

    public List<LabelFilter> getLabelFilters() {
        if (this.labelFilters == null) {
            this.labelFilters = new ArrayList();
            this.writeDirect = false;
        }
        return this.labelFilters;
    }

    public List<NameFilter> getNameFilters() {
        if (this.nameFilters == null) {
            this.nameFilters = new ArrayList();
            this.writeDirect = false;
        }
        return this.nameFilters;
    }

    public List<PropertyFilter> getPropertyFilters() {
        if (this.propertyFilters == null) {
            this.propertyFilters = new ArrayList();
            this.writeDirect = false;
        }
        return this.propertyFilters;
    }

    public List<PropertyPreFilter> getPropertyPreFilters() {
        if (this.propertyPreFilters == null) {
            this.propertyPreFilters = new ArrayList();
            this.writeDirect = false;
        }
        return this.propertyPreFilters;
    }

    public List<ValueFilter> getValueFilters() {
        if (this.valueFilters == null) {
            this.valueFilters = new ArrayList();
            this.writeDirect = false;
        }
        return this.valueFilters;
    }

    public boolean writeDirect(JSONSerializer jSONSerializer) {
        if (jSONSerializer.out.writeDirect && this.writeDirect && jSONSerializer.writeDirect) {
            return true;
        }
        return false;
    }

    /* JADX WARN: Multi-variable type inference failed */
    public void addFilter(SerializeFilter serializeFilter) {
        if (serializeFilter == 0) {
            return;
        }
        if (serializeFilter instanceof PropertyPreFilter) {
            getPropertyPreFilters().add(serializeFilter);
        }
        if (serializeFilter instanceof NameFilter) {
            getNameFilters().add(serializeFilter);
        }
        if (serializeFilter instanceof ValueFilter) {
            getValueFilters().add(serializeFilter);
        }
        if (serializeFilter instanceof ContextValueFilter) {
            getContextValueFilters().add(serializeFilter);
        }
        if (serializeFilter instanceof PropertyFilter) {
            getPropertyFilters().add(serializeFilter);
        }
        if (serializeFilter instanceof BeforeFilter) {
            getBeforeFilters().add(serializeFilter);
        }
        if (serializeFilter instanceof AfterFilter) {
            getAfterFilters().add(serializeFilter);
        }
        if (serializeFilter instanceof LabelFilter) {
            getLabelFilters().add(serializeFilter);
        }
    }

    public boolean applyName(JSONSerializer jSONSerializer, Object obj, String str) {
        List<PropertyPreFilter> list = jSONSerializer.propertyPreFilters;
        if (list != null) {
            Iterator<PropertyPreFilter> it = list.iterator();
            while (it.hasNext()) {
                if (!it.next().apply(jSONSerializer, obj, str)) {
                    return false;
                }
            }
        }
        List<PropertyPreFilter> list2 = this.propertyPreFilters;
        if (list2 != null) {
            Iterator<PropertyPreFilter> it2 = list2.iterator();
            while (it2.hasNext()) {
                if (!it2.next().apply(jSONSerializer, obj, str)) {
                    return false;
                }
            }
            return true;
        }
        return true;
    }

    public boolean apply(JSONSerializer jSONSerializer, Object obj, String str, Object obj2) {
        List<PropertyFilter> list = jSONSerializer.propertyFilters;
        if (list != null) {
            Iterator<PropertyFilter> it = list.iterator();
            while (it.hasNext()) {
                if (!it.next().apply(obj, str, obj2)) {
                    return false;
                }
            }
        }
        List<PropertyFilter> list2 = this.propertyFilters;
        if (list2 != null) {
            Iterator<PropertyFilter> it2 = list2.iterator();
            while (it2.hasNext()) {
                if (!it2.next().apply(obj, str, obj2)) {
                    return false;
                }
            }
            return true;
        }
        return true;
    }

    public String processKey(JSONSerializer jSONSerializer, Object obj, String str, Object obj2) {
        List<NameFilter> list = jSONSerializer.nameFilters;
        if (list != null) {
            Iterator<NameFilter> it = list.iterator();
            while (it.hasNext()) {
                str = it.next().process(obj, str, obj2);
            }
        }
        List<NameFilter> list2 = this.nameFilters;
        if (list2 != null) {
            Iterator<NameFilter> it2 = list2.iterator();
            while (it2.hasNext()) {
                str = it2.next().process(obj, str, obj2);
            }
        }
        return str;
    }

    /* JADX WARN: Removed duplicated region for block: B:13:0x0023  */
    /* JADX WARN: Removed duplicated region for block: B:26:0x005a  */
    /* JADX WARN: Removed duplicated region for block: B:8:0x0019  */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct add '--show-bad-code' argument
    */
    public java.lang.Object processValue(com.alibaba.fastjson.serializer.JSONSerializer r4, com.alibaba.fastjson.serializer.BeanContext r5, java.lang.Object r6, java.lang.String r7, java.lang.Object r8, int r9) {
        /*
            r3 = this;
            if (r8 == 0) goto L2f
            com.alibaba.fastjson.serializer.SerializeWriter r0 = r4.out
            int r0 = r0.features
            com.alibaba.fastjson.serializer.SerializerFeature r2 = com.alibaba.fastjson.serializer.SerializerFeature.WriteNonStringValueAsString
            boolean r0 = com.alibaba.fastjson.serializer.SerializerFeature.isEnabled(r0, r9, r2)
            if (r0 != 0) goto L19
            if (r5 == 0) goto L2f
            int r1 = r5.getFeatures()
            int r0 = r2.mask
            r1 = r1 & r0
            if (r1 == 0) goto L23
        L19:
            boolean r0 = r8 instanceof java.lang.Number
            if (r0 != 0) goto L48
            boolean r0 = r8 instanceof java.lang.Boolean
            if (r0 != 0) goto L5a
            if (r5 == 0) goto L2f
        L23:
            boolean r0 = r5.isJsonDirect()
            if (r0 == 0) goto L2f
            java.lang.String r8 = (java.lang.String) r8
            java.lang.Object r8 = com.alibaba.fastjson.JSON.parse(r8)
        L2f:
            java.util.List<com.alibaba.fastjson.serializer.ValueFilter> r0 = r4.valueFilters
            if (r0 == 0) goto L5f
            java.util.Iterator r1 = r0.iterator()
        L37:
            boolean r0 = r1.hasNext()
            if (r0 == 0) goto L5f
            java.lang.Object r0 = r1.next()
            com.alibaba.fastjson.serializer.ValueFilter r0 = (com.alibaba.fastjson.serializer.ValueFilter) r0
            java.lang.Object r8 = r0.process(r6, r7, r8)
            goto L37
        L48:
            if (r5 == 0) goto L5a
            java.lang.String r1 = r5.getFormat()
            if (r1 == 0) goto L5a
            java.text.DecimalFormat r0 = new java.text.DecimalFormat
            r0.<init>(r1)
            java.lang.String r8 = r0.format(r8)
            goto L2f
        L5a:
            java.lang.String r8 = r8.toString()
            goto L2f
        L5f:
            java.util.List<com.alibaba.fastjson.serializer.ValueFilter> r0 = r3.valueFilters
            if (r0 == 0) goto L78
            java.util.Iterator r1 = r0.iterator()
        L67:
            boolean r0 = r1.hasNext()
            if (r0 == 0) goto L78
            java.lang.Object r0 = r1.next()
            com.alibaba.fastjson.serializer.ValueFilter r0 = (com.alibaba.fastjson.serializer.ValueFilter) r0
            java.lang.Object r8 = r0.process(r6, r7, r8)
            goto L67
        L78:
            java.util.List<com.alibaba.fastjson.serializer.ContextValueFilter> r0 = r4.contextValueFilters
            if (r0 == 0) goto L91
            java.util.Iterator r1 = r0.iterator()
        L80:
            boolean r0 = r1.hasNext()
            if (r0 == 0) goto L91
            java.lang.Object r0 = r1.next()
            com.alibaba.fastjson.serializer.ContextValueFilter r0 = (com.alibaba.fastjson.serializer.ContextValueFilter) r0
            java.lang.Object r8 = r0.process(r5, r6, r7, r8)
            goto L80
        L91:
            java.util.List<com.alibaba.fastjson.serializer.ContextValueFilter> r0 = r3.contextValueFilters
            if (r0 == 0) goto Laa
            java.util.Iterator r1 = r0.iterator()
        L99:
            boolean r0 = r1.hasNext()
            if (r0 == 0) goto Laa
            java.lang.Object r0 = r1.next()
            com.alibaba.fastjson.serializer.ContextValueFilter r0 = (com.alibaba.fastjson.serializer.ContextValueFilter) r0
            java.lang.Object r8 = r0.process(r5, r6, r7, r8)
            goto L99
        Laa:
            return r8
        */
        throw new UnsupportedOperationException("Method not decompiled: com.alibaba.fastjson.serializer.SerializeFilterable.processValue(com.alibaba.fastjson.serializer.JSONSerializer, com.alibaba.fastjson.serializer.BeanContext, java.lang.Object, java.lang.String, java.lang.Object, int):java.lang.Object");
    }
}

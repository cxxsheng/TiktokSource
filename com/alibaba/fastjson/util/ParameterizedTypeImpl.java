package com.alibaba.fastjson.util;

import java.lang.reflect.ParameterizedType;
import java.lang.reflect.Type;
import java.util.Arrays;

/* loaded from: classes17.dex */
public class ParameterizedTypeImpl implements ParameterizedType {
    public final Type[] actualTypeArguments;
    public final Type ownerType;
    public final Type rawType;

    @Override // java.lang.reflect.ParameterizedType
    public Type[] getActualTypeArguments() {
        return this.actualTypeArguments;
    }

    @Override // java.lang.reflect.ParameterizedType
    public Type getOwnerType() {
        return this.ownerType;
    }

    @Override // java.lang.reflect.ParameterizedType
    public Type getRawType() {
        return this.rawType;
    }

    public int hashCode() {
        int iHashCode;
        int iHashCode2;
        Type[] typeArr = this.actualTypeArguments;
        int iHashCode3 = 0;
        if (typeArr != null) {
            iHashCode = Arrays.hashCode(typeArr);
        } else {
            iHashCode = 0;
        }
        int i = iHashCode * 31;
        Type type = this.ownerType;
        if (type != null) {
            iHashCode2 = type.hashCode();
        } else {
            iHashCode2 = 0;
        }
        int i2 = (i + iHashCode2) * 31;
        Type type2 = this.rawType;
        if (type2 != null) {
            iHashCode3 = type2.hashCode();
        }
        return i2 + iHashCode3;
    }

    public boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (obj == null || getClass() != obj.getClass()) {
            return false;
        }
        ParameterizedTypeImpl parameterizedTypeImpl = (ParameterizedTypeImpl) obj;
        if (!Arrays.equals(this.actualTypeArguments, parameterizedTypeImpl.actualTypeArguments)) {
            return false;
        }
        Type type = this.ownerType;
        if (type != null) {
            if (!type.equals(parameterizedTypeImpl.ownerType)) {
                return false;
            }
        } else if (parameterizedTypeImpl.ownerType != null) {
            return false;
        }
        Type type2 = this.rawType;
        Type type3 = parameterizedTypeImpl.rawType;
        if (type2 != null) {
            return type2.equals(type3);
        }
        if (type3 == null) {
            return true;
        }
        return false;
    }

    public ParameterizedTypeImpl(Type[] typeArr, Type type, Type type2) {
        this.actualTypeArguments = typeArr;
        this.ownerType = type;
        this.rawType = type2;
    }
}

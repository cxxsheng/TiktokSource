package com.bytedance.android.live.network.impl.factory;

import X.AbstractC19783912Ly;
import X.C12M5;
import X.C12XG;
import X.C1430760nE7;
import X.C1430970nES;
import X.C1438450nQW;
import X.C1478160oSZ;
import X.C19783112Lq;
import X.C288390BBy;
import X.C288400BBz;
import X.C941030aUE;
import com.bytedance.android.live.base.model.Extra;
import com.bytedance.android.live.network.api.IMiddlewareNetworkService;
import com.bytedance.android.live.network.api.INetworkService;
import com.bytedance.android.live.network.impl.factory.MultiTypeRequestConverterFactory;
import com.bytedance.android.live.network.impl.utils.NetworkGson;
import com.bytedance.android.live.network.response.ExtraResponse;
import com.bytedance.android.live.network.response.RequestError;
import com.bytedance.android.live.network.response.pb.ProtoHeader;
import com.bytedance.android.live.network.response.pb.ProtoResponse;
import com.bytedance.android.live.utility.ServiceManager;
import com.bytedance.android.tools.pbadapter.runtime.IProtoDecoder;
import com.bytedance.android.tools.pbadapter.runtime.ProtoReader;
import com.bytedance.common.profilesdk.ProfileManager;
import com.bytedance.frameworks.baselib.network.http.retrofit.converter.gson.GsonConverterFactory;
import com.bytedance.memoryx.StringBuilderCache;
import com.bytedance.mt.protector.impl.GsonProtectorUtils;
import com.bytedance.qss.common.catcher.CatcherTrace;
import com.bytedance.retrofit2.Converter;
import com.bytedance.retrofit2.Retrofit;
import com.bytedance.retrofit2.client.Header;
import com.bytedance.retrofit2.mime.TypedInput;
import com.bytedance.retrofit2.mime.TypedOutput;
import com.bytedance.tools.kcp.modelx.runtime.FlexModel;
import java.io.IOException;
import java.lang.annotation.Annotation;
import java.lang.reflect.ParameterizedType;
import java.lang.reflect.Type;
import java.lang.reflect.TypeVariable;
import java.util.ArrayList;
import java.util.Collection;
import java.util.HashSet;
import java.util.List;
import java.util.Map;
import java.util.Set;
import kotlin.Pair;
import kotlin.Result;
import kotlin.ResultKt;
import kotlin.Unit;
import kotlin.collections.ArraysKt___ArraysKt;
import kotlin.collections.CollectionsKt___CollectionsKt;
import kotlin.collections.SetsKt__SetsJVMKt;
import kotlin.collections.SetsKt__SetsKt;
import kotlin.collections.SetsKt___SetsKt;
import kotlin.jvm.functions.Function0;
import kotlin.jvm.functions.Function1;
import kotlin.jvm.internal.ALambdaS116S0400000_39;
import kotlin.jvm.internal.Intrinsics;
import kotlin.jvm.internal.TypeIntrinsics;

/* loaded from: classes35.dex */
public final class MultiTypeRequestConverterFactory extends Converter.Factory {
    public final GsonConverterFactory LIZ;
    public final ThreadLocal<ProtoReader> LIZIZ;

    /* loaded from: classes25.dex */
    public final class LazyDataProtoDecoder implements IProtoDecoder<C1478160oSZ> {
        public LazyDataProtoDecoder() {
        }

        /* JADX WARN: Can't rename method to resolve collision */
        @Override // com.bytedance.android.tools.pbadapter.runtime.IProtoDecoder
        public C1478160oSZ decode(ProtoReader reader) {
            Intrinsics.checkNotNullParameter(reader, "reader");
            return new C1478160oSZ(null, reader.readByteArray());
        }
    }

    /* loaded from: classes25.dex */
    public final class LazyExtraProtoDecoder implements IProtoDecoder<C1430970nES> {
        public LazyExtraProtoDecoder() {
        }

        /* JADX WARN: Can't rename method to resolve collision */
        @Override // com.bytedance.android.tools.pbadapter.runtime.IProtoDecoder
        public C1430970nES decode(ProtoReader reader) {
            Intrinsics.checkNotNullParameter(reader, "reader");
            return new C1430970nES(null, reader.readByteArray());
        }
    }

    public MultiTypeRequestConverterFactory(GsonConverterFactory gsonConverterFactory) {
        Intrinsics.checkNotNullParameter(gsonConverterFactory, "gsonConverterFactory");
        this.LIZ = gsonConverterFactory;
        this.LIZIZ = new ThreadLocal<>();
    }

    public static Object LIZ(Class cls) {
        if (Intrinsics.areEqual(cls, Unit.class)) {
            return Unit.INSTANCE;
        }
        if (Intrinsics.areEqual(cls, Object.class)) {
            return new Object();
        }
        return cls.newInstance();
    }

    /* loaded from: classes16.dex */
    public final class EmptyBodyProtoDecoder<T> implements IProtoDecoder<T> {
        public final /* synthetic */ MultiTypeRequestConverterFactory this$0;
        public final Class<T> type;

        @Override // com.bytedance.android.tools.pbadapter.runtime.IProtoDecoder
        public T decode(ProtoReader reader) throws IOException {
            Intrinsics.checkNotNullParameter(reader, "reader");
            long jBeginMessage = reader.beginMessage();
            while (reader.nextTag() != -1) {
                C1438450nQW.LIZIZ(reader);
            }
            reader.endMessage(jBeginMessage);
            MultiTypeRequestConverterFactory multiTypeRequestConverterFactory = this.this$0;
            Class<T> cls = this.type;
            multiTypeRequestConverterFactory.getClass();
            return (T) MultiTypeRequestConverterFactory.LIZ(cls);
        }

        public EmptyBodyProtoDecoder(MultiTypeRequestConverterFactory multiTypeRequestConverterFactory, Class<T> type) {
            Intrinsics.checkNotNullParameter(type, "type");
            this.this$0 = multiTypeRequestConverterFactory;
            this.type = type;
        }
    }

    public static final Class<?> LJ(ParameterizedType parameterizedType) {
        Class<?> cls;
        Type[] actualTypeArguments = parameterizedType.getActualTypeArguments();
        Intrinsics.checkNotNullExpressionValue(actualTypeArguments, "getActualTypeArguments(...)");
        Object objSingleOrNull = ArraysKt___ArraysKt.singleOrNull(actualTypeArguments);
        if ((objSingleOrNull instanceof Class) && (cls = (Class) objSingleOrNull) != null) {
            return cls;
        }
        StringBuilder sb = StringBuilderCache.get();
        sb.append("First type argument of type [");
        sb.append(parameterizedType);
        sb.append("] must be class.");
        String strRelease = StringBuilderCache.release(sb);
        strRelease.toString();
        throw new IllegalStateException(strRelease);
    }

    public final ProtoReader LJFF(TypedInput typedInput) {
        ProtoReader protoReader = this.LIZIZ.get();
        if (protoReader == null) {
            protoReader = new ProtoReader();
            this.LIZIZ.set(protoReader);
        }
        protoReader.setup(new C12XG(typedInput.in(), 0, (int) typedInput.length()));
        return protoReader;
    }

    public final IProtoDecoder<?> LIZLLL(Class<?> cls) {
        if (Intrinsics.areEqual(cls, Object.class)) {
            return new EmptyBodyProtoDecoder(this, Object.class);
        }
        if (Intrinsics.areEqual(cls, Unit.class)) {
            return new EmptyBodyProtoDecoder(this, Unit.class);
        }
        if (Intrinsics.areEqual(cls, C1478160oSZ.class)) {
            return new LazyDataProtoDecoder();
        }
        if (Intrinsics.areEqual(cls, C1430970nES.class)) {
            return new LazyExtraProtoDecoder();
        }
        IProtoDecoder<?> protoDecoder = ((IMiddlewareNetworkService) ServiceManager.LJIIJ(INetworkService.class)).getProtoDecoder(cls);
        Intrinsics.checkNotNullExpressionValue(protoDecoder, "getProtoDecoder(...)");
        return protoDecoder;
    }

    public static void LIZJ(RequestError requestError, ProtoHeader protoHeader) {
        requestError.message = protoHeader.message;
        requestError.prompts = protoHeader.prompts;
        requestError.alert = protoHeader.alert;
    }

    public static Extra LIZIZ(ProtoHeader protoHeader, Class cls) throws IllegalAccessException, InstantiationException {
        boolean z;
        Extra extra;
        String str = protoHeader.extraJsonString;
        if (str != null && str.length() != 0) {
            z = false;
        } else {
            z = true;
        }
        if (z) {
            Object objNewInstance = cls.newInstance();
            Intrinsics.checkNotNull(objNewInstance, "null cannot be cast to non-null type com.bytedance.android.live.base.model.Extra");
            extra = (Extra) objNewInstance;
        } else {
            Object objFromJson = GsonProtectorUtils.fromJson(NetworkGson.INSTANCE.getInstance(), protoHeader.extraJsonString, (Class<Object>) cls);
            if (objFromJson == null) {
                objFromJson = cls.newInstance();
            }
            Intrinsics.checkNotNull(objFromJson, "null cannot be cast to non-null type com.bytedance.android.live.base.model.Extra");
            extra = (Extra) objFromJson;
        }
        extra.now = protoHeader.now;
        return extra;
    }

    @Override // com.bytedance.retrofit2.Converter.Factory
    public final Converter<?, Header> headerConverter(Type type, Annotation[] annotationArr, Retrofit retrofit) {
        return this.LIZ.headerConverter(type, annotationArr, retrofit);
    }

    @Override // com.bytedance.retrofit2.Converter.Factory
    public final Converter<?, Object> objectConverter(Type type, Annotation[] annotationArr, Retrofit retrofit) {
        return this.LIZ.objectConverter(type, annotationArr, retrofit);
    }

    @Override // com.bytedance.retrofit2.Converter.Factory
    public final Converter<?, String> stringConverter(Type type, Annotation[] annotationArr, Retrofit retrofit) {
        return this.LIZ.stringConverter(type, annotationArr, retrofit);
    }

    public static C19783112Lq LJI(Type type, Set set, int i) {
        Class cls;
        Type genericSuperclass;
        Class cls2;
        Type genericSuperclass2;
        int i2;
        Type type2;
        if (!(type instanceof ParameterizedType)) {
            if (type instanceof Class) {
                Type genericSuperclass3 = ((Class) type).getGenericSuperclass();
                if (genericSuperclass3 != null) {
                    return LJI(genericSuperclass3, set, i);
                }
                String str = "genericSuperclass of " + type + " must not be null";
                str.toString();
                throw new IllegalStateException(str);
            }
            StringBuilder sb = StringBuilderCache.get();
            sb.append("Unable to get generic super class for ");
            sb.append(type.getClass());
            String strRelease = StringBuilderCache.release(sb);
            strRelease.toString();
            throw new IllegalStateException(strRelease);
        }
        ParameterizedType parameterizedType = (ParameterizedType) type;
        if (CollectionsKt___CollectionsKt.contains(set, parameterizedType.getRawType())) {
            Type rawType = parameterizedType.getRawType();
            Intrinsics.checkNotNull(rawType, "null cannot be cast to non-null type java.lang.Class<*>");
            Type type3 = parameterizedType.getActualTypeArguments()[i];
            Intrinsics.checkNotNullExpressionValue(type3, "get(...)");
            return new C19783112Lq((Class) rawType, type3, i, true);
        }
        boolean z = type instanceof Class;
        if (z) {
            genericSuperclass = ((Class) type).getGenericSuperclass();
        } else {
            Type rawType2 = parameterizedType.getRawType();
            if ((rawType2 instanceof Class) && (cls = (Class) rawType2) != null) {
                genericSuperclass = cls.getGenericSuperclass();
            }
            String str2 = "failed to get genericSuperclass for " + type;
            str2.toString();
            throw new IllegalStateException(str2);
        }
        if (genericSuperclass != null) {
            if (!(genericSuperclass instanceof ParameterizedType)) {
                if (genericSuperclass instanceof Class) {
                    Type genericSuperclass4 = ((Class) genericSuperclass).getGenericSuperclass();
                    if (genericSuperclass4 != null) {
                        return LJI(genericSuperclass4, set, i);
                    }
                    String str3 = "failed to get super class of " + genericSuperclass;
                    str3.toString();
                    throw new IllegalStateException(str3);
                }
                String str4 = "Unable to get generic super class for " + genericSuperclass.getClass();
                str4.toString();
                throw new IllegalStateException(str4);
            }
            ParameterizedType parameterizedType2 = (ParameterizedType) genericSuperclass;
            Type rawType3 = parameterizedType2.getRawType();
            Intrinsics.checkNotNull(rawType3, "null cannot be cast to non-null type java.lang.Class<*>");
            Class cls3 = (Class) rawType3;
            if (set.contains(cls3)) {
                i2 = i;
            } else {
                if (z) {
                    genericSuperclass2 = ((Class) type).getGenericSuperclass();
                } else {
                    Type rawType4 = parameterizedType.getRawType();
                    if ((rawType4 instanceof Class) && (cls2 = (Class) rawType4) != null) {
                        genericSuperclass2 = cls2.getGenericSuperclass();
                    }
                    String str5 = "super class of " + type + " must not be null";
                    str5.toString();
                    throw new IllegalStateException(str5);
                }
                if (genericSuperclass2 != null) {
                    C19783112Lq c19783112LqLJI = LJI(genericSuperclass2, set, i);
                    if (c19783112LqLJI.LIZLLL) {
                        return c19783112LqLJI;
                    }
                    i2 = c19783112LqLJI.LIZJ;
                }
                String str52 = "super class of " + type + " must not be null";
                str52.toString();
                throw new IllegalStateException(str52);
            }
            Type type4 = parameterizedType2.getActualTypeArguments()[i2];
            int i3 = -1;
            if (type4 instanceof TypeVariable) {
                Type rawType5 = parameterizedType.getRawType();
                Intrinsics.checkNotNull(rawType5, "null cannot be cast to non-null type java.lang.Class<*>");
                TypeVariable[] typeParameters = ((Class) rawType5).getTypeParameters();
                Intrinsics.checkNotNullExpressionValue(typeParameters, "getTypeParameters(...)");
                int length = typeParameters.length;
                int i4 = 0;
                while (true) {
                    if (i4 >= length) {
                        break;
                    }
                    if (Intrinsics.areEqual(typeParameters[i4].getName(), ((TypeVariable) type4).getName())) {
                        i3 = i4;
                        break;
                    }
                    i4++;
                }
                boolean z2 = !(parameterizedType.getActualTypeArguments()[i3] instanceof TypeVariable);
                if (z2) {
                    type2 = parameterizedType.getActualTypeArguments()[i3];
                } else {
                    type2 = C19783112Lq.LJ;
                }
                Intrinsics.checkNotNull(type2);
                return new C19783112Lq(cls3, type2, i3, z2);
            }
            if (type4 instanceof Class) {
                return new C19783112Lq(cls3, type4, -1, true);
            }
            String str6 = i + " of type args of genericSuperClass of " + type + " must be class or type variable";
            str6.toString();
            throw new IllegalStateException(str6);
        }
        String str22 = "failed to get genericSuperclass for " + type;
        str22.toString();
        throw new IllegalStateException(str22);
    }

    @Override // com.bytedance.retrofit2.Converter.Factory
    public final Converter<TypedInput, ?> responseBodyConverter(final Type type, final Annotation[] annotations, final Retrofit retrofit) {
        Object objCreateFailure;
        final Class cls;
        C19783112Lq c19783112Lq;
        Pair pair;
        Class cls2;
        Class cls3;
        Pair pair2;
        Intrinsics.checkNotNullParameter(type, "type");
        Intrinsics.checkNotNullParameter(annotations, "annotations");
        Intrinsics.checkNotNullParameter(retrofit, "retrofit");
        if (Intrinsics.areEqual(type, AbstractC19783912Ly.class)) {
            final ALambdaS116S0400000_39 aLambdaS116S0400000_39 = new ALambdaS116S0400000_39(this, type, annotations, retrofit, 1);
            final Class<AbstractC19783912Ly> cls4 = AbstractC19783912Ly.class;
            final Function0 function0 = null;
            final Class<AbstractC19783912Ly> cls5 = AbstractC19783912Ly.class;
            final Class<Unit> cls6 = Unit.class;
            final Class<Extra> cls7 = Extra.class;
            return new Converter<TypedInput, Object>(this, cls4, function0, cls5, cls6, cls7, aLambdaS116S0400000_39) { // from class: X.12Ls
                public final Type LIZ;
                public final Function0<Collection<Object>> LIZIZ;
                public final Class<?> LIZJ;
                public final Class<?> LIZLLL;
                public final Class<?> LJ;
                public final Function1<TypedInput, Object> LJFF;
                public final /* synthetic */ MultiTypeRequestConverterFactory LJI;

                @Override // com.bytedance.retrofit2.Converter
                public final Object convert(TypedInput typedInput) throws IOException {
                    Collection<Object> collectionInvoke;
                    Extra extra;
                    Pair pair3;
                    TypedInput typedInput2 = typedInput;
                    Intrinsics.checkNotNullParameter(typedInput2, "typedInput");
                    if (!Intrinsics.areEqual(typedInput2.mimeType(), "application/x-protobuf")) {
                        return this.LJFF.invoke(typedInput2);
                    }
                    ProtoReader protoReaderLJFF = this.LJI.LJFF(typedInput2);
                    ProtoResponse protoResponseCreateFrom = ProtoResponse.createFrom(protoReaderLJFF);
                    Intrinsics.checkNotNullExpressionValue(protoResponseCreateFrom, "createFrom(...)");
                    byte[] bArr = protoResponseCreateFrom.body;
                    Object objLIZ = null;
                    if (bArr != null) {
                        protoReaderLJFF.setup(new C12XH(bArr));
                    } else {
                        protoReaderLJFF = null;
                    }
                    ProtoHeader protoHeader = protoResponseCreateFrom.header;
                    if (protoHeader != null) {
                        if (protoHeader.statusCode == 0) {
                            MultiTypeRequestConverterFactory multiTypeRequestConverterFactory = this.LJI;
                            Function0<Collection<Object>> function02 = this.LIZIZ;
                            if (function02 != null) {
                                collectionInvoke = function02.invoke();
                            } else {
                                collectionInvoke = null;
                            }
                            if (protoReaderLJFF != null) {
                                long jBeginMessage = protoReaderLJFF.beginMessage();
                                extra = null;
                                while (true) {
                                    int iNextTag = protoReaderLJFF.nextTag();
                                    if (iNextTag == -1) {
                                        break;
                                    }
                                    if (iNextTag != 1) {
                                        if (iNextTag == 2 && !Intrinsics.areEqual(this.LJ, Extra.class)) {
                                            Object objDecode = multiTypeRequestConverterFactory.LIZLLL(this.LJ).decode(protoReaderLJFF);
                                            Intrinsics.checkNotNull(objDecode, "null cannot be cast to non-null type com.bytedance.android.live.base.model.Extra");
                                            extra = (Extra) objDecode;
                                        } else {
                                            C1438450nQW.LIZIZ(protoReaderLJFF);
                                        }
                                    } else {
                                        Object objDecode2 = multiTypeRequestConverterFactory.LIZLLL(this.LIZLLL).decode(protoReaderLJFF);
                                        if (collectionInvoke != null) {
                                            Intrinsics.checkNotNull(objDecode2);
                                            collectionInvoke.add(objDecode2);
                                        } else {
                                            objLIZ = objDecode2;
                                        }
                                    }
                                }
                                protoReaderLJFF.endMessage(jBeginMessage);
                            } else {
                                extra = null;
                            }
                            if (collectionInvoke == null) {
                                if (objLIZ == null) {
                                    if (FlexModel.class.isAssignableFrom(this.LIZLLL)) {
                                        Class<?> cls8 = this.LIZLLL;
                                        Intrinsics.checkNotNull(cls8, "null cannot be cast to non-null type java.lang.Class<com.bytedance.tools.kcp.modelx.runtime.FlexModel<*>>");
                                        objLIZ = C21248617yr.LIZLLL(cls8);
                                    } else {
                                        Class<?> cls9 = this.LIZLLL;
                                        multiTypeRequestConverterFactory.getClass();
                                        objLIZ = MultiTypeRequestConverterFactory.LIZ(cls9);
                                    }
                                }
                            } else {
                                objLIZ = collectionInvoke;
                            }
                            if (extra == null) {
                                extra = new Extra();
                            }
                            multiTypeRequestConverterFactory.getClass();
                            extra.now = protoHeader.now;
                            if (collectionInvoke != null) {
                                pair3 = new Pair(collectionInvoke, extra);
                            } else {
                                pair3 = new Pair(objLIZ, extra);
                            }
                            Object first = pair3.getFirst();
                            Extra extra2 = (Extra) pair3.getSecond();
                            if (AbstractC19783912Ly.class.isAssignableFrom(this.LIZJ)) {
                                return new C19783812Lx(extra2);
                            }
                            if (C12M5.class.isAssignableFrom(this.LIZJ)) {
                                return new C12M1(first, extra2);
                            }
                            if (ExtraResponse.class.isAssignableFrom(this.LIZJ)) {
                                return new C12M6(first, extra2);
                            }
                            StringBuilder sb = StringBuilderCache.get();
                            sb.append("Response type [");
                            sb.append(this.LIZJ);
                            sb.append("] is not supported");
                            String strRelease = StringBuilderCache.release(sb);
                            strRelease.toString();
                            throw new IllegalStateException(strRelease);
                        }
                        if (AbstractC19783912Ly.class.isAssignableFrom(this.LIZJ)) {
                            int i = protoHeader.statusCode;
                            MultiTypeRequestConverterFactory multiTypeRequestConverterFactory2 = this.LJI;
                            RequestError requestError = new RequestError();
                            multiTypeRequestConverterFactory2.getClass();
                            MultiTypeRequestConverterFactory.LIZJ(requestError, protoHeader);
                            MultiTypeRequestConverterFactory multiTypeRequestConverterFactory3 = this.LJI;
                            Class<?> cls10 = this.LJ;
                            multiTypeRequestConverterFactory3.getClass();
                            return new C19783612Lv(i, requestError, MultiTypeRequestConverterFactory.LIZIZ(protoHeader, cls10));
                        }
                        if (C12M5.class.isAssignableFrom(this.LIZJ)) {
                            int i2 = protoHeader.statusCode;
                            MultiTypeRequestConverterFactory multiTypeRequestConverterFactory4 = this.LJI;
                            RequestError requestError2 = new RequestError();
                            multiTypeRequestConverterFactory4.getClass();
                            MultiTypeRequestConverterFactory.LIZJ(requestError2, protoHeader);
                            MultiTypeRequestConverterFactory multiTypeRequestConverterFactory5 = this.LJI;
                            Class<?> cls11 = this.LJ;
                            multiTypeRequestConverterFactory5.getClass();
                            return new C12M0(i2, requestError2, MultiTypeRequestConverterFactory.LIZIZ(protoHeader, cls11));
                        }
                        if (ExtraResponse.class.isAssignableFrom(this.LIZJ)) {
                            int i3 = protoHeader.statusCode;
                            MultiTypeRequestConverterFactory multiTypeRequestConverterFactory6 = this.LJI;
                            RequestError requestError3 = new RequestError();
                            multiTypeRequestConverterFactory6.getClass();
                            MultiTypeRequestConverterFactory.LIZJ(requestError3, protoHeader);
                            MultiTypeRequestConverterFactory multiTypeRequestConverterFactory7 = this.LJI;
                            Class<?> cls12 = this.LJ;
                            multiTypeRequestConverterFactory7.getClass();
                            return new C12M3(i3, requestError3, MultiTypeRequestConverterFactory.LIZIZ(protoHeader, cls12));
                        }
                        StringBuilder sb2 = StringBuilderCache.get();
                        sb2.append("Response type [");
                        sb2.append(this.LIZJ);
                        sb2.append("] is not supported");
                        String strRelease2 = StringBuilderCache.release(sb2);
                        strRelease2.toString();
                        throw new IllegalStateException(strRelease2);
                    }
                    StringBuilder sb3 = StringBuilderCache.get();
                    sb3.append("Response missing header: ");
                    sb3.append(this.LIZ);
                    String strRelease3 = StringBuilderCache.release(sb3);
                    strRelease3.toString();
                    throw new IllegalArgumentException(strRelease3);
                }

                /* JADX WARN: Multi-variable type inference failed */
                {
                    Intrinsics.checkNotNullParameter(cls4, "type");
                    Intrinsics.checkNotNullParameter(cls5, "rawType");
                    Intrinsics.checkNotNullParameter(cls6, "dataClassType");
                    Intrinsics.checkNotNullParameter(cls7, "extraType");
                    Intrinsics.checkNotNullParameter(aLambdaS116S0400000_39, "handleJson");
                    this.LJI = this;
                    this.LIZ = cls4;
                    this.LIZIZ = function0;
                    this.LIZJ = cls5;
                    this.LIZLLL = cls6;
                    this.LJ = cls7;
                    this.LJFF = aLambdaS116S0400000_39;
                }
            };
        }
        if (!(type instanceof ParameterizedType)) {
            return this.LIZ.responseBodyConverter(type, annotations, retrofit);
        }
        final ParameterizedType parameterizedType = (ParameterizedType) type;
        Type rawType = parameterizedType.getRawType();
        Intrinsics.checkNotNull(rawType, "null cannot be cast to non-null type java.lang.Class<*>");
        if (ExtraResponse.class.isAssignableFrom((Class) rawType)) {
            final ALambdaS116S0400000_39 aLambdaS116S0400000_392 = new ALambdaS116S0400000_39(this, type, annotations, retrofit, 2);
            Type rawType2 = parameterizedType.getRawType();
            Intrinsics.checkNotNull(rawType2, "null cannot be cast to non-null type java.lang.Class<*>");
            final Class cls8 = (Class) rawType2;
            if (CollectionsKt___CollectionsKt.contains(SetsKt__SetsKt.setOf((Object[]) new Class[]{C12M5.class, ExtraResponse.class}), cls8)) {
                if (C12M5.class.isAssignableFrom(cls8)) {
                    C19783112Lq c19783112LqLJI = LJI(parameterizedType, SetsKt__SetsJVMKt.setOf(C12M5.class), 0);
                    c19783112LqLJI.LIZ();
                    pair = new Pair(c19783112LqLJI.LIZIZ, Extra.class);
                } else {
                    C19783112Lq c19783112LqLJI2 = LJI(parameterizedType, SetsKt__SetsJVMKt.setOf(ExtraResponse.class), 0);
                    c19783112LqLJI2.LIZ();
                    Type type2 = c19783112LqLJI2.LIZIZ;
                    C19783112Lq c19783112LqLJI3 = LJI(parameterizedType, SetsKt__SetsJVMKt.setOf(ExtraResponse.class), 1);
                    c19783112LqLJI3.LIZ();
                    pair = new Pair(type2, c19783112LqLJI3.LIZIZ);
                }
                Type type3 = (Type) pair.getFirst();
                Type type4 = (Type) pair.getSecond();
                boolean z = type4 instanceof Class;
                if (z && Extra.class.isAssignableFrom((Class) type4)) {
                    if (z) {
                        cls2 = (Class) type4;
                    } else if (type4 instanceof ParameterizedType) {
                        Type rawType3 = ((ParameterizedType) type4).getRawType();
                        Intrinsics.checkNotNull(rawType3, "null cannot be cast to non-null type java.lang.Class<*>");
                        cls2 = (Class) rawType3;
                    } else {
                        StringBuilder sb = StringBuilderCache.get();
                        sb.append("Unable to get classType for ");
                        sb.append(type4.getClass());
                        String strRelease = StringBuilderCache.release(sb);
                        strRelease.toString();
                        throw new IllegalStateException(strRelease);
                    }
                    if (true ^ Collection.class.isAssignableFrom(cls2)) {
                        boolean z2 = type3 instanceof Class;
                        if (z2) {
                            cls3 = (Class) type3;
                        } else if (type3 instanceof ParameterizedType) {
                            Type rawType4 = ((ParameterizedType) type3).getRawType();
                            Intrinsics.checkNotNull(rawType4, "null cannot be cast to non-null type java.lang.Class<*>");
                            cls3 = (Class) rawType4;
                        } else {
                            StringBuilder sb2 = StringBuilderCache.get();
                            sb2.append("Unable to get classType for ");
                            sb2.append(type3.getClass());
                            String strRelease2 = StringBuilderCache.release(sb2);
                            strRelease2.toString();
                            throw new IllegalStateException(strRelease2);
                        }
                        if (Intrinsics.areEqual(cls3, List.class)) {
                            if (type3 instanceof ParameterizedType) {
                                pair2 = new Pair((MultiTypeRequestConverterFactory$handleCustomResponse$5) new Function0<Collection<Object>>() { // from class: com.bytedance.android.live.network.impl.factory.MultiTypeRequestConverterFactory$handleCustomResponse$5
                                    @Override // kotlin.jvm.functions.Function0
                                    public /* bridge */ /* synthetic */ Collection<Object> invoke() {
                                        return TypeIntrinsics.asMutableCollection(new ArrayList());
                                    }
                                }, LJ((ParameterizedType) type3));
                            } else {
                                StringBuilder sb3 = StringBuilderCache.get();
                                sb3.append("Type [");
                                sb3.append(type3);
                                sb3.append("] must have one type argument.");
                                String strRelease3 = StringBuilderCache.release(sb3);
                                strRelease3.toString();
                                throw new IllegalStateException(strRelease3);
                            }
                        } else if (Intrinsics.areEqual(cls3, Set.class)) {
                            if (type3 instanceof ParameterizedType) {
                                pair2 = new Pair((MultiTypeRequestConverterFactory$handleCustomResponse$7) new Function0<Collection<Object>>() { // from class: com.bytedance.android.live.network.impl.factory.MultiTypeRequestConverterFactory$handleCustomResponse$7
                                    @Override // kotlin.jvm.functions.Function0
                                    public /* bridge */ /* synthetic */ Collection<Object> invoke() {
                                        return TypeIntrinsics.asMutableCollection(new HashSet());
                                    }
                                }, LJ((ParameterizedType) type3));
                            } else {
                                StringBuilder sb4 = StringBuilderCache.get();
                                sb4.append("Type [");
                                sb4.append(type3);
                                sb4.append("] must have one type argument.");
                                String strRelease4 = StringBuilderCache.release(sb4);
                                strRelease4.toString();
                                throw new IllegalStateException(strRelease4);
                            }
                        } else if ((!cls3.isInterface() || FlexModel.class.isAssignableFrom(cls3)) && !Collection.class.isAssignableFrom(cls3) && !Map.class.isAssignableFrom(cls3) && z2) {
                            pair2 = new Pair(null, type3);
                        } else {
                            StringBuilder sb5 = StringBuilderCache.get();
                            sb5.append("Unsupported data type: ");
                            sb5.append(type3);
                            String strRelease5 = StringBuilderCache.release(sb5);
                            strRelease5.toString();
                            throw new IllegalStateException(strRelease5);
                        }
                        final Function0 function02 = (Function0) pair2.getFirst();
                        final Class cls9 = (Class) pair2.getSecond();
                        final Class cls10 = (Class) type4;
                        return new Converter<TypedInput, Object>(this, parameterizedType, function02, cls8, cls9, cls10, aLambdaS116S0400000_392) { // from class: X.12Ls
                            public final Type LIZ;
                            public final Function0<Collection<Object>> LIZIZ;
                            public final Class<?> LIZJ;
                            public final Class<?> LIZLLL;
                            public final Class<?> LJ;
                            public final Function1<TypedInput, Object> LJFF;
                            public final /* synthetic */ MultiTypeRequestConverterFactory LJI;

                            @Override // com.bytedance.retrofit2.Converter
                            public final Object convert(TypedInput typedInput) throws IOException {
                                Collection<Object> collectionInvoke;
                                Extra extra;
                                Pair pair3;
                                TypedInput typedInput2 = typedInput;
                                Intrinsics.checkNotNullParameter(typedInput2, "typedInput");
                                if (!Intrinsics.areEqual(typedInput2.mimeType(), "application/x-protobuf")) {
                                    return this.LJFF.invoke(typedInput2);
                                }
                                ProtoReader protoReaderLJFF = this.LJI.LJFF(typedInput2);
                                ProtoResponse protoResponseCreateFrom = ProtoResponse.createFrom(protoReaderLJFF);
                                Intrinsics.checkNotNullExpressionValue(protoResponseCreateFrom, "createFrom(...)");
                                byte[] bArr = protoResponseCreateFrom.body;
                                Object objLIZ = null;
                                if (bArr != null) {
                                    protoReaderLJFF.setup(new C12XH(bArr));
                                } else {
                                    protoReaderLJFF = null;
                                }
                                ProtoHeader protoHeader = protoResponseCreateFrom.header;
                                if (protoHeader != null) {
                                    if (protoHeader.statusCode == 0) {
                                        MultiTypeRequestConverterFactory multiTypeRequestConverterFactory = this.LJI;
                                        Function0<Collection<Object>> function022 = this.LIZIZ;
                                        if (function022 != null) {
                                            collectionInvoke = function022.invoke();
                                        } else {
                                            collectionInvoke = null;
                                        }
                                        if (protoReaderLJFF != null) {
                                            long jBeginMessage = protoReaderLJFF.beginMessage();
                                            extra = null;
                                            while (true) {
                                                int iNextTag = protoReaderLJFF.nextTag();
                                                if (iNextTag == -1) {
                                                    break;
                                                }
                                                if (iNextTag != 1) {
                                                    if (iNextTag == 2 && !Intrinsics.areEqual(this.LJ, Extra.class)) {
                                                        Object objDecode = multiTypeRequestConverterFactory.LIZLLL(this.LJ).decode(protoReaderLJFF);
                                                        Intrinsics.checkNotNull(objDecode, "null cannot be cast to non-null type com.bytedance.android.live.base.model.Extra");
                                                        extra = (Extra) objDecode;
                                                    } else {
                                                        C1438450nQW.LIZIZ(protoReaderLJFF);
                                                    }
                                                } else {
                                                    Object objDecode2 = multiTypeRequestConverterFactory.LIZLLL(this.LIZLLL).decode(protoReaderLJFF);
                                                    if (collectionInvoke != null) {
                                                        Intrinsics.checkNotNull(objDecode2);
                                                        collectionInvoke.add(objDecode2);
                                                    } else {
                                                        objLIZ = objDecode2;
                                                    }
                                                }
                                            }
                                            protoReaderLJFF.endMessage(jBeginMessage);
                                        } else {
                                            extra = null;
                                        }
                                        if (collectionInvoke == null) {
                                            if (objLIZ == null) {
                                                if (FlexModel.class.isAssignableFrom(this.LIZLLL)) {
                                                    Class<?> cls82 = this.LIZLLL;
                                                    Intrinsics.checkNotNull(cls82, "null cannot be cast to non-null type java.lang.Class<com.bytedance.tools.kcp.modelx.runtime.FlexModel<*>>");
                                                    objLIZ = C21248617yr.LIZLLL(cls82);
                                                } else {
                                                    Class<?> cls92 = this.LIZLLL;
                                                    multiTypeRequestConverterFactory.getClass();
                                                    objLIZ = MultiTypeRequestConverterFactory.LIZ(cls92);
                                                }
                                            }
                                        } else {
                                            objLIZ = collectionInvoke;
                                        }
                                        if (extra == null) {
                                            extra = new Extra();
                                        }
                                        multiTypeRequestConverterFactory.getClass();
                                        extra.now = protoHeader.now;
                                        if (collectionInvoke != null) {
                                            pair3 = new Pair(collectionInvoke, extra);
                                        } else {
                                            pair3 = new Pair(objLIZ, extra);
                                        }
                                        Object first = pair3.getFirst();
                                        Extra extra2 = (Extra) pair3.getSecond();
                                        if (AbstractC19783912Ly.class.isAssignableFrom(this.LIZJ)) {
                                            return new C19783812Lx(extra2);
                                        }
                                        if (C12M5.class.isAssignableFrom(this.LIZJ)) {
                                            return new C12M1(first, extra2);
                                        }
                                        if (ExtraResponse.class.isAssignableFrom(this.LIZJ)) {
                                            return new C12M6(first, extra2);
                                        }
                                        StringBuilder sb6 = StringBuilderCache.get();
                                        sb6.append("Response type [");
                                        sb6.append(this.LIZJ);
                                        sb6.append("] is not supported");
                                        String strRelease6 = StringBuilderCache.release(sb6);
                                        strRelease6.toString();
                                        throw new IllegalStateException(strRelease6);
                                    }
                                    if (AbstractC19783912Ly.class.isAssignableFrom(this.LIZJ)) {
                                        int i = protoHeader.statusCode;
                                        MultiTypeRequestConverterFactory multiTypeRequestConverterFactory2 = this.LJI;
                                        RequestError requestError = new RequestError();
                                        multiTypeRequestConverterFactory2.getClass();
                                        MultiTypeRequestConverterFactory.LIZJ(requestError, protoHeader);
                                        MultiTypeRequestConverterFactory multiTypeRequestConverterFactory3 = this.LJI;
                                        Class<?> cls102 = this.LJ;
                                        multiTypeRequestConverterFactory3.getClass();
                                        return new C19783612Lv(i, requestError, MultiTypeRequestConverterFactory.LIZIZ(protoHeader, cls102));
                                    }
                                    if (C12M5.class.isAssignableFrom(this.LIZJ)) {
                                        int i2 = protoHeader.statusCode;
                                        MultiTypeRequestConverterFactory multiTypeRequestConverterFactory4 = this.LJI;
                                        RequestError requestError2 = new RequestError();
                                        multiTypeRequestConverterFactory4.getClass();
                                        MultiTypeRequestConverterFactory.LIZJ(requestError2, protoHeader);
                                        MultiTypeRequestConverterFactory multiTypeRequestConverterFactory5 = this.LJI;
                                        Class<?> cls11 = this.LJ;
                                        multiTypeRequestConverterFactory5.getClass();
                                        return new C12M0(i2, requestError2, MultiTypeRequestConverterFactory.LIZIZ(protoHeader, cls11));
                                    }
                                    if (ExtraResponse.class.isAssignableFrom(this.LIZJ)) {
                                        int i3 = protoHeader.statusCode;
                                        MultiTypeRequestConverterFactory multiTypeRequestConverterFactory6 = this.LJI;
                                        RequestError requestError3 = new RequestError();
                                        multiTypeRequestConverterFactory6.getClass();
                                        MultiTypeRequestConverterFactory.LIZJ(requestError3, protoHeader);
                                        MultiTypeRequestConverterFactory multiTypeRequestConverterFactory7 = this.LJI;
                                        Class<?> cls12 = this.LJ;
                                        multiTypeRequestConverterFactory7.getClass();
                                        return new C12M3(i3, requestError3, MultiTypeRequestConverterFactory.LIZIZ(protoHeader, cls12));
                                    }
                                    StringBuilder sb22 = StringBuilderCache.get();
                                    sb22.append("Response type [");
                                    sb22.append(this.LIZJ);
                                    sb22.append("] is not supported");
                                    String strRelease22 = StringBuilderCache.release(sb22);
                                    strRelease22.toString();
                                    throw new IllegalStateException(strRelease22);
                                }
                                StringBuilder sb32 = StringBuilderCache.get();
                                sb32.append("Response missing header: ");
                                sb32.append(this.LIZ);
                                String strRelease32 = StringBuilderCache.release(sb32);
                                strRelease32.toString();
                                throw new IllegalArgumentException(strRelease32);
                            }

                            /* JADX WARN: Multi-variable type inference failed */
                            {
                                Intrinsics.checkNotNullParameter(parameterizedType, "type");
                                Intrinsics.checkNotNullParameter(cls8, "rawType");
                                Intrinsics.checkNotNullParameter(cls9, "dataClassType");
                                Intrinsics.checkNotNullParameter(cls10, "extraType");
                                Intrinsics.checkNotNullParameter(aLambdaS116S0400000_392, "handleJson");
                                this.LJI = this;
                                this.LIZ = parameterizedType;
                                this.LIZIZ = function02;
                                this.LIZJ = cls8;
                                this.LIZLLL = cls9;
                                this.LJ = cls10;
                                this.LJFF = aLambdaS116S0400000_392;
                            }
                        };
                    }
                    StringBuilder sb6 = StringBuilderCache.get();
                    sb6.append("Extra must not be collection: ");
                    sb6.append(parameterizedType);
                    String strRelease6 = StringBuilderCache.release(sb6);
                    strRelease6.toString();
                    throw new IllegalStateException(strRelease6);
                }
                StringBuilder sb7 = StringBuilderCache.get();
                sb7.append("Unsupported extra type: [");
                sb7.append(type4);
                sb7.append(']');
                String strRelease7 = StringBuilderCache.release(sb7);
                strRelease7.toString();
                throw new IllegalStateException(strRelease7);
            }
            StringBuilder sb8 = StringBuilderCache.get();
            sb8.append("Response type [");
            sb8.append(cls8);
            sb8.append("] is not supported");
            String strRelease8 = StringBuilderCache.release(sb8);
            strRelease8.toString();
            throw new IllegalStateException(strRelease8);
        }
        try {
            Set of = SetsKt__SetsKt.setOf((Object[]) new Class[]{C1430760nE7.class, C288390BBy.class});
            Set of2 = SetsKt__SetsKt.setOf((Object[]) new Class[]{C941030aUE.class, C288400BBz.class});
            if (CollectionsKt___CollectionsKt.contains(of2, parameterizedType.getRawType())) {
                Type rawType5 = parameterizedType.getRawType();
                Intrinsics.checkNotNull(rawType5, "null cannot be cast to non-null type java.lang.Class<*>");
                Type type5 = parameterizedType.getActualTypeArguments()[0];
                Intrinsics.checkNotNull(type5, "null cannot be cast to non-null type java.lang.Class<*>");
                C19783112Lq c19783112Lq2 = new C19783112Lq((Class) rawType5, (Class) type5, -1, true);
                Type rawType6 = parameterizedType.getRawType();
                Intrinsics.checkNotNull(rawType6, "null cannot be cast to non-null type java.lang.Class<*>");
                objCreateFailure = new Pair(c19783112Lq2, new C19783112Lq((Class) rawType6, Extra.class, -1, true));
            } else if (CollectionsKt___CollectionsKt.contains(of, parameterizedType.getRawType())) {
                Type rawType7 = parameterizedType.getRawType();
                Intrinsics.checkNotNull(rawType7, "null cannot be cast to non-null type java.lang.Class<*>");
                Type type6 = parameterizedType.getActualTypeArguments()[0];
                Intrinsics.checkNotNull(type6, "null cannot be cast to non-null type java.lang.Class<*>");
                C19783112Lq c19783112Lq3 = new C19783112Lq((Class) rawType7, (Class) type6, -1, true);
                Type rawType8 = parameterizedType.getRawType();
                Intrinsics.checkNotNull(rawType8, "null cannot be cast to non-null type java.lang.Class<*>");
                Type type7 = parameterizedType.getActualTypeArguments()[1];
                Intrinsics.checkNotNull(type7, "null cannot be cast to non-null type java.lang.Class<*>");
                objCreateFailure = new Pair(c19783112Lq3, new C19783112Lq((Class) rawType8, (Class) type7, -1, true));
            } else {
                C19783112Lq c19783112LqLJI4 = LJI(parameterizedType, SetsKt___SetsKt.plus(of, (Iterable) of2), 0);
                c19783112LqLJI4.LIZ();
                if (of.contains(c19783112LqLJI4.LIZ)) {
                    c19783112Lq = LJI(parameterizedType, SetsKt___SetsKt.plus(of, (Iterable) of2), 1);
                    c19783112Lq.LIZ();
                } else {
                    c19783112Lq = new C19783112Lq(c19783112LqLJI4.LIZ, Extra.class, -1, true);
                }
                objCreateFailure = new Pair(c19783112LqLJI4, c19783112Lq);
            }
            Result.m1866constructorimpl(objCreateFailure);
        } catch (Throwable th) {
            CatcherTrace.reportThrowable(th, "c.b.a.l.n.im.fac.mul37", "res5dandextyp3", "java/lang/Throwable", ProfileManager.VERSION);
            objCreateFailure = ResultKt.createFailure(th);
            Result.m1866constructorimpl(objCreateFailure);
        }
        if (Result.m1872isFailureimpl(objCreateFailure)) {
            objCreateFailure = null;
        }
        Pair pair3 = (Pair) objCreateFailure;
        if (pair3 == null) {
            return this.LIZ.responseBodyConverter(type, annotations, retrofit);
        }
        final C19783112Lq c19783112Lq4 = (C19783112Lq) pair3.getFirst();
        final C19783112Lq c19783112Lq5 = (C19783112Lq) pair3.getSecond();
        Type rawType9 = parameterizedType.getRawType();
        if ((rawType9 instanceof Class) && (cls = (Class) rawType9) != null) {
            return new Converter() { // from class: X.12Lr
                /* JADX WARN: Removed duplicated region for block: B:147:0x03ee  */
                /* JADX WARN: Removed duplicated region for block: B:176:0x01cd A[SYNTHETIC] */
                /* JADX WARN: Removed duplicated region for block: B:177:0x026a A[SYNTHETIC] */
                /* JADX WARN: Removed duplicated region for block: B:180:0x0240 A[SYNTHETIC] */
                /* JADX WARN: Removed duplicated region for block: B:182:? A[RETURN, SYNTHETIC] */
                /* JADX WARN: Removed duplicated region for block: B:85:0x01ca  */
                /* JADX WARN: Type inference failed for: r0v17, types: [R extends com.bytedance.android.live.base.model.Extra, com.bytedance.android.live.base.model.Extra] */
                /* JADX WARN: Type inference failed for: r0v36, types: [R extends com.bytedance.android.live.base.model.Extra, com.bytedance.android.live.base.model.Extra] */
                /* JADX WARN: Type inference failed for: r2v10, types: [R extends com.bytedance.android.live.base.model.Extra, com.bytedance.android.live.base.model.Extra] */
                /* JADX WARN: Type inference failed for: r2v26, types: [R extends com.bytedance.android.live.base.model.Extra, com.bytedance.android.live.base.model.Extra] */
                @Override // com.bytedance.retrofit2.Converter
                /*
                    Code decompiled incorrectly, please refer to instructions dump.
                    To view partially-correct add '--show-bad-code' argument
                */
                public final java.lang.Object convert(java.lang.Object r18) throws java.lang.IllegalAccessException, java.lang.InstantiationException, java.io.IOException {
                    /*
                        Method dump skipped, instructions count: 1057
                        To view this dump add '--comments-level debug' option
                    */
                    throw new UnsupportedOperationException("Method not decompiled: X.C19783212Lr.convert(java.lang.Object):java.lang.Object");
                }
            };
        }
        return this.LIZ.responseBodyConverter(type, annotations, retrofit);
    }

    @Override // com.bytedance.retrofit2.Converter.Factory
    public final Converter<?, TypedOutput> requestBodyConverter(Type type, Annotation[] parameterAnnotations, Annotation[] methodAnnotations, Retrofit retrofit) {
        Intrinsics.checkNotNullParameter(type, "type");
        Intrinsics.checkNotNullParameter(parameterAnnotations, "parameterAnnotations");
        Intrinsics.checkNotNullParameter(methodAnnotations, "methodAnnotations");
        Intrinsics.checkNotNullParameter(retrofit, "retrofit");
        return this.LIZ.requestBodyConverter(type, parameterAnnotations, methodAnnotations, retrofit);
    }
}

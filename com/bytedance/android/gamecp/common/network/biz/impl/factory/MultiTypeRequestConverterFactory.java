package com.bytedance.android.gamecp.common.network.biz.impl.factory;

import X.AbstractC19782212Lh;
import X.AbstractC19782412Lj;
import X.C12CP;
import X.C12J1;
import X.C12J3;
import X.C12XG;
import X.C1438450nQW;
import X.C19759312Cm;
import X.C19759412Cn;
import X.C19782612Ll;
import X.C19782812Ln;
import X.C646030PFm;
import com.bytedance.android.gamecp.base.network.response.RequestError;
import com.bytedance.android.gamecp.common.network.biz.impl.factory.MultiTypeRequestConverterFactory;
import com.bytedance.android.gamecp.common.network.networklib.response.ExtraResponse;
import com.bytedance.android.gamecp.host_api.model.network.Extra;
import com.bytedance.android.gamecp.host_api.util.gson.GsonHelper;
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
import java.io.IOException;
import java.io.InputStream;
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
import kotlin.jvm.internal.ALambdaS105S0400000_27;
import kotlin.jvm.internal.Intrinsics;
import kotlin.jvm.internal.TypeIntrinsics;

/* loaded from: classes35.dex */
public final class MultiTypeRequestConverterFactory extends Converter.Factory {
    public final GsonConverterFactory LIZ;
    public final ThreadLocal<ProtoReader> LIZIZ;

    public static final class UnitProtoDecoder implements IProtoDecoder<Unit> {
        public static final UnitProtoDecoder INSTANCE = new UnitProtoDecoder();

        @Override // com.bytedance.android.tools.pbadapter.runtime.IProtoDecoder
        public /* bridge */ /* synthetic */ Unit decode(ProtoReader protoReader) throws IOException {
            decode2(protoReader);
            return Unit.INSTANCE;
        }

        /* renamed from: decode, reason: avoid collision after fix types in other method */
        public void decode2(ProtoReader reader) throws IOException {
            Intrinsics.checkNotNullParameter(reader, "reader");
            long jBeginMessage = reader.beginMessage();
            while (reader.nextTag() != -1) {
                C1438450nQW.LIZIZ(reader);
            }
            reader.endMessage(jBeginMessage);
        }
    }

    public static final class AnyProtoDecoder implements IProtoDecoder<Object> {
        public final Object value;

        public AnyProtoDecoder(Object value) {
            Intrinsics.checkNotNullParameter(value, "value");
            this.value = value;
        }

        @Override // com.bytedance.android.tools.pbadapter.runtime.IProtoDecoder
        public Object decode(ProtoReader reader) throws IOException {
            Intrinsics.checkNotNullParameter(reader, "reader");
            long jBeginMessage = reader.beginMessage();
            while (reader.nextTag() != -1) {
                C1438450nQW.LIZIZ(reader);
            }
            reader.endMessage(jBeginMessage);
            return this.value;
        }
    }

    public MultiTypeRequestConverterFactory(GsonConverterFactory gsonConverterFactory) {
        Intrinsics.checkNotNullParameter(gsonConverterFactory, "gsonConverterFactory");
        this.LIZ = gsonConverterFactory;
        this.LIZIZ = new ThreadLocal<>();
    }

    public static final Class<?> LIZLLL(ParameterizedType parameterizedType) {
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

    public final IProtoDecoder<?> LIZJ(Class<?> cls) {
        IProtoDecoder<?> protoDecoder;
        if (Intrinsics.areEqual(cls, Object.class)) {
            return new AnyProtoDecoder(new Object());
        }
        if (Intrinsics.areEqual(cls, Unit.class)) {
            return UnitProtoDecoder.INSTANCE;
        }
        C12CP c12cp = (C12CP) C646030PFm.LIZ(C12CP.class);
        if (c12cp != null && (protoDecoder = c12cp.getProtoDecoder(cls)) != null) {
            return protoDecoder;
        }
        return new AnyProtoDecoder(new Object());
    }

    public final ProtoReader LJ(InputStream inputStream) throws IOException {
        int iAvailable;
        ProtoReader protoReader = this.LIZIZ.get();
        if (protoReader == null) {
            protoReader = new ProtoReader();
            this.LIZIZ.set(protoReader);
        }
        try {
            iAvailable = inputStream.available();
        } catch (IOException e) {
            CatcherTrace.reportThrowable(e, "c.b.a.t.pbadapter.ru.ProtoDataSourceFactory", "c", "java/io/IOException", ProfileManager.VERSION);
            iAvailable = -1;
        }
        protoReader.setup(new C12XG(inputStream, 0, iAvailable));
        return protoReader;
    }

    public static void LIZIZ(RequestError requestError, C19782612Ll c19782612Ll) {
        requestError.message = c19782612Ll.LIZIZ;
        requestError.prompts = c19782612Ll.LIZJ;
        requestError.alert = c19782612Ll.LIZLLL;
    }

    public static Extra LIZ(C19782612Ll c19782612Ll, Class cls) throws IllegalAccessException, InstantiationException {
        boolean z;
        Extra extra;
        String str = c19782612Ll.LJFF;
        if (str != null && str.length() != 0) {
            z = false;
        } else {
            z = true;
        }
        if (z) {
            Object objNewInstance = cls.newInstance();
            Intrinsics.checkNotNull(objNewInstance, "null cannot be cast to non-null type com.bytedance.android.gamecp.host_api.model.network.Extra");
            extra = (Extra) objNewInstance;
        } else {
            Object objFromJson = GsonProtectorUtils.fromJson(GsonHelper.get(), c19782612Ll.LJFF, (Class<Object>) cls);
            if (objFromJson == null) {
                objFromJson = cls.newInstance();
            }
            Intrinsics.checkNotNull(objFromJson, "null cannot be cast to non-null type com.bytedance.android.gamecp.host_api.model.network.Extra");
            extra = (Extra) objFromJson;
        }
        extra.now = c19782612Ll.LJ;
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

    public static C19782812Ln LJFF(Type type, Set set, int i) {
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
                    return LJFF(genericSuperclass3, set, i);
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
            return new C19782812Ln((Class) rawType, type3, i, true);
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
                        return LJFF(genericSuperclass4, set, i);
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
                    C19782812Ln c19782812LnLJFF = LJFF(genericSuperclass2, set, i);
                    if (c19782812LnLJFF.LIZLLL) {
                        return c19782812LnLJFF;
                    }
                    i2 = c19782812LnLJFF.LIZJ;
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
                    type2 = C19782812Ln.LJ;
                }
                Intrinsics.checkNotNull(type2);
                return new C19782812Ln(cls3, type2, i3, z2);
            }
            if (type4 instanceof Class) {
                return new C19782812Ln(cls3, type4, -1, true);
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
        C19782812Ln c19782812Ln;
        Pair pair;
        Class cls2;
        Pair pair2;
        Intrinsics.checkNotNullParameter(type, "type");
        Intrinsics.checkNotNullParameter(annotations, "annotations");
        Intrinsics.checkNotNullParameter(retrofit, "retrofit");
        if (Intrinsics.areEqual(type, AbstractC19782412Lj.class)) {
            final ALambdaS105S0400000_27 aLambdaS105S0400000_27 = new ALambdaS105S0400000_27(this, type, annotations, retrofit, 0);
            final Class<AbstractC19782412Lj> cls3 = AbstractC19782412Lj.class;
            final Function0 function0 = null;
            final Class<AbstractC19782412Lj> cls4 = AbstractC19782412Lj.class;
            final Class<Unit> cls5 = Unit.class;
            final Class<Extra> cls6 = Extra.class;
            return new Converter<TypedInput, Object>(this, cls3, function0, cls4, cls5, cls6, aLambdaS105S0400000_27) { // from class: X.12LY
                public final Type LIZ;
                public final Function0<Collection<Object>> LIZIZ;
                public final Class<?> LIZJ;
                public final Class<?> LIZLLL;
                public final Class<?> LJ;
                public final Function1<TypedInput, Object> LJFF;
                public final /* synthetic */ MultiTypeRequestConverterFactory LJI;

                @Override // com.bytedance.retrofit2.Converter
                public final Object convert(TypedInput typedInput) throws IllegalAccessException, InstantiationException, IOException {
                    Collection<Object> collectionInvoke;
                    Extra extra;
                    Pair pair3;
                    TypedInput typedInput2 = typedInput;
                    Intrinsics.checkNotNullParameter(typedInput2, "typedInput");
                    if (!Intrinsics.areEqual(typedInput2.mimeType(), "application/x-protobuf")) {
                        return this.LJFF.invoke(typedInput2);
                    }
                    MultiTypeRequestConverterFactory multiTypeRequestConverterFactory = this.LJI;
                    InputStream inputStreamIn = typedInput2.in();
                    Intrinsics.checkNotNullExpressionValue(inputStreamIn, "in(...)");
                    ProtoReader protoReaderLJ = multiTypeRequestConverterFactory.LJ(inputStreamIn);
                    C19782512Lk c19782512LkLIZ = C19782512Lk.LIZ(protoReaderLJ);
                    Intrinsics.checkNotNullExpressionValue(c19782512LkLIZ, "createFrom(...)");
                    byte[] bArr = c19782512LkLIZ.LIZIZ;
                    Object objNewInstance = null;
                    if (bArr != null) {
                        protoReaderLJ.setup(new C12XH(bArr));
                    } else {
                        protoReaderLJ = null;
                    }
                    C19782612Ll c19782612Ll = c19782512LkLIZ.LIZ;
                    if (c19782612Ll != null) {
                        if (c19782612Ll.LIZ == 0) {
                            MultiTypeRequestConverterFactory multiTypeRequestConverterFactory2 = this.LJI;
                            Function0<Collection<Object>> function02 = this.LIZIZ;
                            if (function02 != null) {
                                collectionInvoke = function02.invoke();
                            } else {
                                collectionInvoke = null;
                            }
                            if (protoReaderLJ != null) {
                                long jBeginMessage = protoReaderLJ.beginMessage();
                                extra = null;
                                while (true) {
                                    int iNextTag = protoReaderLJ.nextTag();
                                    if (iNextTag == -1) {
                                        break;
                                    }
                                    if (iNextTag != 1) {
                                        if (iNextTag == 2 && !Intrinsics.areEqual(this.LJ, Extra.class)) {
                                            Object objDecode = multiTypeRequestConverterFactory2.LIZJ(this.LJ).decode(protoReaderLJ);
                                            Intrinsics.checkNotNull(objDecode, "null cannot be cast to non-null type com.bytedance.android.gamecp.host_api.model.network.Extra");
                                            extra = (Extra) objDecode;
                                        } else {
                                            C1438450nQW.LIZIZ(protoReaderLJ);
                                        }
                                    } else {
                                        Object objDecode2 = multiTypeRequestConverterFactory2.LIZJ(this.LIZLLL).decode(protoReaderLJ);
                                        if (collectionInvoke != null) {
                                            Intrinsics.checkNotNull(objDecode2);
                                            collectionInvoke.add(objDecode2);
                                        } else {
                                            objNewInstance = objDecode2;
                                        }
                                    }
                                }
                                protoReaderLJ.endMessage(jBeginMessage);
                            } else {
                                extra = null;
                            }
                            if (collectionInvoke == null) {
                                if (objNewInstance == null) {
                                    objNewInstance = this.LIZLLL.newInstance();
                                }
                            } else {
                                objNewInstance = collectionInvoke;
                            }
                            if (extra == null) {
                                extra = new Extra();
                            }
                            multiTypeRequestConverterFactory2.getClass();
                            extra.now = c19782612Ll.LJ;
                            if (collectionInvoke != null) {
                                pair3 = new Pair(collectionInvoke, extra);
                            } else {
                                pair3 = new Pair(objNewInstance, extra);
                            }
                            Object first = pair3.getFirst();
                            Extra extra2 = (Extra) pair3.getSecond();
                            if (AbstractC19782412Lj.class.isAssignableFrom(this.LIZJ)) {
                                return new C19781812Ld(extra2);
                            }
                            if (AbstractC19782212Lh.class.isAssignableFrom(this.LIZJ)) {
                                return new C12J7(first, extra2);
                            }
                            if (ExtraResponse.class.isAssignableFrom(this.LIZJ)) {
                                return new C12J9(first, extra2);
                            }
                            StringBuilder sb = StringBuilderCache.get();
                            sb.append("Response type [");
                            sb.append(this.LIZJ);
                            sb.append("] is not supported");
                            String strRelease = StringBuilderCache.release(sb);
                            strRelease.toString();
                            throw new IllegalStateException(strRelease);
                        }
                        if (AbstractC19782412Lj.class.isAssignableFrom(this.LIZJ)) {
                            int i = c19782612Ll.LIZ;
                            MultiTypeRequestConverterFactory multiTypeRequestConverterFactory3 = this.LJI;
                            RequestError requestError = new RequestError();
                            multiTypeRequestConverterFactory3.getClass();
                            MultiTypeRequestConverterFactory.LIZIZ(requestError, c19782612Ll);
                            MultiTypeRequestConverterFactory multiTypeRequestConverterFactory4 = this.LJI;
                            Class<?> cls7 = this.LJ;
                            multiTypeRequestConverterFactory4.getClass();
                            return new C19781712Lc(i, requestError, MultiTypeRequestConverterFactory.LIZ(c19782612Ll, cls7));
                        }
                        if (AbstractC19782212Lh.class.isAssignableFrom(this.LIZJ)) {
                            int i2 = c19782612Ll.LIZ;
                            MultiTypeRequestConverterFactory multiTypeRequestConverterFactory5 = this.LJI;
                            RequestError requestError2 = new RequestError();
                            multiTypeRequestConverterFactory5.getClass();
                            MultiTypeRequestConverterFactory.LIZIZ(requestError2, c19782612Ll);
                            MultiTypeRequestConverterFactory multiTypeRequestConverterFactory6 = this.LJI;
                            Class<?> cls8 = this.LJ;
                            multiTypeRequestConverterFactory6.getClass();
                            return new C12J6(i2, requestError2, MultiTypeRequestConverterFactory.LIZ(c19782612Ll, cls8));
                        }
                        if (ExtraResponse.class.isAssignableFrom(this.LIZJ)) {
                            int i3 = c19782612Ll.LIZ;
                            MultiTypeRequestConverterFactory multiTypeRequestConverterFactory7 = this.LJI;
                            RequestError requestError3 = new RequestError();
                            multiTypeRequestConverterFactory7.getClass();
                            MultiTypeRequestConverterFactory.LIZIZ(requestError3, c19782612Ll);
                            MultiTypeRequestConverterFactory multiTypeRequestConverterFactory8 = this.LJI;
                            Class<?> cls9 = this.LJ;
                            multiTypeRequestConverterFactory8.getClass();
                            return new C12J8(i3, requestError3, MultiTypeRequestConverterFactory.LIZ(c19782612Ll, cls9));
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
                    Intrinsics.checkNotNullParameter(cls3, "type");
                    Intrinsics.checkNotNullParameter(cls4, "rawType");
                    Intrinsics.checkNotNullParameter(cls5, "dataClassType");
                    Intrinsics.checkNotNullParameter(cls6, "extraType");
                    Intrinsics.checkNotNullParameter(aLambdaS105S0400000_27, "handleJson");
                    this.LJI = this;
                    this.LIZ = cls3;
                    this.LIZIZ = function0;
                    this.LIZJ = cls4;
                    this.LIZLLL = cls5;
                    this.LJ = cls6;
                    this.LJFF = aLambdaS105S0400000_27;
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
            final ALambdaS105S0400000_27 aLambdaS105S0400000_272 = new ALambdaS105S0400000_27(this, type, annotations, retrofit, 1);
            Type rawType2 = parameterizedType.getRawType();
            Intrinsics.checkNotNull(rawType2, "null cannot be cast to non-null type java.lang.Class<*>");
            final Class cls7 = (Class) rawType2;
            if (CollectionsKt___CollectionsKt.contains(SetsKt__SetsKt.setOf((Object[]) new Class[]{AbstractC19782212Lh.class, ExtraResponse.class}), cls7)) {
                if (AbstractC19782212Lh.class.isAssignableFrom(cls7)) {
                    C19782812Ln c19782812LnLJFF = LJFF(parameterizedType, SetsKt__SetsJVMKt.setOf(AbstractC19782212Lh.class), 0);
                    c19782812LnLJFF.LIZ();
                    pair = new Pair(c19782812LnLJFF.LIZIZ, Extra.class);
                } else {
                    C19782812Ln c19782812LnLJFF2 = LJFF(parameterizedType, SetsKt__SetsJVMKt.setOf(ExtraResponse.class), 0);
                    c19782812LnLJFF2.LIZ();
                    Type type2 = c19782812LnLJFF2.LIZIZ;
                    C19782812Ln c19782812LnLJFF3 = LJFF(parameterizedType, SetsKt__SetsJVMKt.setOf(ExtraResponse.class), 1);
                    c19782812LnLJFF3.LIZ();
                    pair = new Pair(type2, c19782812LnLJFF3.LIZIZ);
                }
                Type type3 = (Type) pair.getFirst();
                Type type4 = (Type) pair.getSecond();
                if (type4 instanceof Class) {
                    if (true ^ Collection.class.isAssignableFrom((Class) type4)) {
                        boolean z = type3 instanceof Class;
                        if (z) {
                            cls2 = (Class) type3;
                        } else if (type3 instanceof ParameterizedType) {
                            Type rawType3 = ((ParameterizedType) type3).getRawType();
                            Intrinsics.checkNotNull(rawType3, "null cannot be cast to non-null type java.lang.Class<*>");
                            cls2 = (Class) rawType3;
                        } else {
                            StringBuilder sb = StringBuilderCache.get();
                            sb.append("Unable to get classType for ");
                            sb.append(type3.getClass());
                            String strRelease = StringBuilderCache.release(sb);
                            strRelease.toString();
                            throw new IllegalStateException(strRelease);
                        }
                        if (Intrinsics.areEqual(cls2, List.class)) {
                            if (type3 instanceof ParameterizedType) {
                                pair2 = new Pair((MultiTypeRequestConverterFactory$handleCustomResponse$5) new Function0<Collection<Object>>() { // from class: com.bytedance.android.gamecp.common.network.biz.impl.factory.MultiTypeRequestConverterFactory$handleCustomResponse$5
                                    @Override // kotlin.jvm.functions.Function0
                                    public /* bridge */ /* synthetic */ Collection<Object> invoke() {
                                        return TypeIntrinsics.asMutableCollection(new ArrayList());
                                    }
                                }, LIZLLL((ParameterizedType) type3));
                            } else {
                                StringBuilder sb2 = StringBuilderCache.get();
                                sb2.append("Type [");
                                sb2.append(type3);
                                sb2.append("] must have one type argument.");
                                String strRelease2 = StringBuilderCache.release(sb2);
                                strRelease2.toString();
                                throw new IllegalStateException(strRelease2);
                            }
                        } else if (Intrinsics.areEqual(cls2, Set.class)) {
                            if (type3 instanceof ParameterizedType) {
                                pair2 = new Pair((MultiTypeRequestConverterFactory$handleCustomResponse$7) new Function0<Collection<Object>>() { // from class: com.bytedance.android.gamecp.common.network.biz.impl.factory.MultiTypeRequestConverterFactory$handleCustomResponse$7
                                    @Override // kotlin.jvm.functions.Function0
                                    public /* bridge */ /* synthetic */ Collection<Object> invoke() {
                                        return TypeIntrinsics.asMutableCollection(new HashSet());
                                    }
                                }, LIZLLL((ParameterizedType) type3));
                            } else {
                                StringBuilder sb3 = StringBuilderCache.get();
                                sb3.append("Type [");
                                sb3.append(type3);
                                sb3.append("] must have one type argument.");
                                String strRelease3 = StringBuilderCache.release(sb3);
                                strRelease3.toString();
                                throw new IllegalStateException(strRelease3);
                            }
                        } else if (!cls2.isInterface() && !Collection.class.isAssignableFrom(cls2) && !Map.class.isAssignableFrom(cls2) && z) {
                            pair2 = new Pair(null, type3);
                        } else {
                            StringBuilder sb4 = StringBuilderCache.get();
                            sb4.append("Unsupported data type: ");
                            sb4.append(type3);
                            String strRelease4 = StringBuilderCache.release(sb4);
                            strRelease4.toString();
                            throw new IllegalStateException(strRelease4);
                        }
                        final Function0 function02 = (Function0) pair2.getFirst();
                        final Class cls8 = (Class) pair2.getSecond();
                        final Class cls9 = (Class) type4;
                        return new Converter<TypedInput, Object>(this, parameterizedType, function02, cls7, cls8, cls9, aLambdaS105S0400000_272) { // from class: X.12LY
                            public final Type LIZ;
                            public final Function0<Collection<Object>> LIZIZ;
                            public final Class<?> LIZJ;
                            public final Class<?> LIZLLL;
                            public final Class<?> LJ;
                            public final Function1<TypedInput, Object> LJFF;
                            public final /* synthetic */ MultiTypeRequestConverterFactory LJI;

                            @Override // com.bytedance.retrofit2.Converter
                            public final Object convert(TypedInput typedInput) throws IllegalAccessException, InstantiationException, IOException {
                                Collection<Object> collectionInvoke;
                                Extra extra;
                                Pair pair3;
                                TypedInput typedInput2 = typedInput;
                                Intrinsics.checkNotNullParameter(typedInput2, "typedInput");
                                if (!Intrinsics.areEqual(typedInput2.mimeType(), "application/x-protobuf")) {
                                    return this.LJFF.invoke(typedInput2);
                                }
                                MultiTypeRequestConverterFactory multiTypeRequestConverterFactory = this.LJI;
                                InputStream inputStreamIn = typedInput2.in();
                                Intrinsics.checkNotNullExpressionValue(inputStreamIn, "in(...)");
                                ProtoReader protoReaderLJ = multiTypeRequestConverterFactory.LJ(inputStreamIn);
                                C19782512Lk c19782512LkLIZ = C19782512Lk.LIZ(protoReaderLJ);
                                Intrinsics.checkNotNullExpressionValue(c19782512LkLIZ, "createFrom(...)");
                                byte[] bArr = c19782512LkLIZ.LIZIZ;
                                Object objNewInstance = null;
                                if (bArr != null) {
                                    protoReaderLJ.setup(new C12XH(bArr));
                                } else {
                                    protoReaderLJ = null;
                                }
                                C19782612Ll c19782612Ll = c19782512LkLIZ.LIZ;
                                if (c19782612Ll != null) {
                                    if (c19782612Ll.LIZ == 0) {
                                        MultiTypeRequestConverterFactory multiTypeRequestConverterFactory2 = this.LJI;
                                        Function0<Collection<Object>> function022 = this.LIZIZ;
                                        if (function022 != null) {
                                            collectionInvoke = function022.invoke();
                                        } else {
                                            collectionInvoke = null;
                                        }
                                        if (protoReaderLJ != null) {
                                            long jBeginMessage = protoReaderLJ.beginMessage();
                                            extra = null;
                                            while (true) {
                                                int iNextTag = protoReaderLJ.nextTag();
                                                if (iNextTag == -1) {
                                                    break;
                                                }
                                                if (iNextTag != 1) {
                                                    if (iNextTag == 2 && !Intrinsics.areEqual(this.LJ, Extra.class)) {
                                                        Object objDecode = multiTypeRequestConverterFactory2.LIZJ(this.LJ).decode(protoReaderLJ);
                                                        Intrinsics.checkNotNull(objDecode, "null cannot be cast to non-null type com.bytedance.android.gamecp.host_api.model.network.Extra");
                                                        extra = (Extra) objDecode;
                                                    } else {
                                                        C1438450nQW.LIZIZ(protoReaderLJ);
                                                    }
                                                } else {
                                                    Object objDecode2 = multiTypeRequestConverterFactory2.LIZJ(this.LIZLLL).decode(protoReaderLJ);
                                                    if (collectionInvoke != null) {
                                                        Intrinsics.checkNotNull(objDecode2);
                                                        collectionInvoke.add(objDecode2);
                                                    } else {
                                                        objNewInstance = objDecode2;
                                                    }
                                                }
                                            }
                                            protoReaderLJ.endMessage(jBeginMessage);
                                        } else {
                                            extra = null;
                                        }
                                        if (collectionInvoke == null) {
                                            if (objNewInstance == null) {
                                                objNewInstance = this.LIZLLL.newInstance();
                                            }
                                        } else {
                                            objNewInstance = collectionInvoke;
                                        }
                                        if (extra == null) {
                                            extra = new Extra();
                                        }
                                        multiTypeRequestConverterFactory2.getClass();
                                        extra.now = c19782612Ll.LJ;
                                        if (collectionInvoke != null) {
                                            pair3 = new Pair(collectionInvoke, extra);
                                        } else {
                                            pair3 = new Pair(objNewInstance, extra);
                                        }
                                        Object first = pair3.getFirst();
                                        Extra extra2 = (Extra) pair3.getSecond();
                                        if (AbstractC19782412Lj.class.isAssignableFrom(this.LIZJ)) {
                                            return new C19781812Ld(extra2);
                                        }
                                        if (AbstractC19782212Lh.class.isAssignableFrom(this.LIZJ)) {
                                            return new C12J7(first, extra2);
                                        }
                                        if (ExtraResponse.class.isAssignableFrom(this.LIZJ)) {
                                            return new C12J9(first, extra2);
                                        }
                                        StringBuilder sb5 = StringBuilderCache.get();
                                        sb5.append("Response type [");
                                        sb5.append(this.LIZJ);
                                        sb5.append("] is not supported");
                                        String strRelease5 = StringBuilderCache.release(sb5);
                                        strRelease5.toString();
                                        throw new IllegalStateException(strRelease5);
                                    }
                                    if (AbstractC19782412Lj.class.isAssignableFrom(this.LIZJ)) {
                                        int i = c19782612Ll.LIZ;
                                        MultiTypeRequestConverterFactory multiTypeRequestConverterFactory3 = this.LJI;
                                        RequestError requestError = new RequestError();
                                        multiTypeRequestConverterFactory3.getClass();
                                        MultiTypeRequestConverterFactory.LIZIZ(requestError, c19782612Ll);
                                        MultiTypeRequestConverterFactory multiTypeRequestConverterFactory4 = this.LJI;
                                        Class<?> cls72 = this.LJ;
                                        multiTypeRequestConverterFactory4.getClass();
                                        return new C19781712Lc(i, requestError, MultiTypeRequestConverterFactory.LIZ(c19782612Ll, cls72));
                                    }
                                    if (AbstractC19782212Lh.class.isAssignableFrom(this.LIZJ)) {
                                        int i2 = c19782612Ll.LIZ;
                                        MultiTypeRequestConverterFactory multiTypeRequestConverterFactory5 = this.LJI;
                                        RequestError requestError2 = new RequestError();
                                        multiTypeRequestConverterFactory5.getClass();
                                        MultiTypeRequestConverterFactory.LIZIZ(requestError2, c19782612Ll);
                                        MultiTypeRequestConverterFactory multiTypeRequestConverterFactory6 = this.LJI;
                                        Class<?> cls82 = this.LJ;
                                        multiTypeRequestConverterFactory6.getClass();
                                        return new C12J6(i2, requestError2, MultiTypeRequestConverterFactory.LIZ(c19782612Ll, cls82));
                                    }
                                    if (ExtraResponse.class.isAssignableFrom(this.LIZJ)) {
                                        int i3 = c19782612Ll.LIZ;
                                        MultiTypeRequestConverterFactory multiTypeRequestConverterFactory7 = this.LJI;
                                        RequestError requestError3 = new RequestError();
                                        multiTypeRequestConverterFactory7.getClass();
                                        MultiTypeRequestConverterFactory.LIZIZ(requestError3, c19782612Ll);
                                        MultiTypeRequestConverterFactory multiTypeRequestConverterFactory8 = this.LJI;
                                        Class<?> cls92 = this.LJ;
                                        multiTypeRequestConverterFactory8.getClass();
                                        return new C12J8(i3, requestError3, MultiTypeRequestConverterFactory.LIZ(c19782612Ll, cls92));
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
                                Intrinsics.checkNotNullParameter(cls7, "rawType");
                                Intrinsics.checkNotNullParameter(cls8, "dataClassType");
                                Intrinsics.checkNotNullParameter(cls9, "extraType");
                                Intrinsics.checkNotNullParameter(aLambdaS105S0400000_272, "handleJson");
                                this.LJI = this;
                                this.LIZ = parameterizedType;
                                this.LIZIZ = function02;
                                this.LIZJ = cls7;
                                this.LIZLLL = cls8;
                                this.LJ = cls9;
                                this.LJFF = aLambdaS105S0400000_272;
                            }
                        };
                    }
                    StringBuilder sb5 = StringBuilderCache.get();
                    sb5.append("Extra must not be collection: ");
                    sb5.append(parameterizedType);
                    String strRelease5 = StringBuilderCache.release(sb5);
                    strRelease5.toString();
                    throw new IllegalStateException(strRelease5);
                }
                StringBuilder sb6 = StringBuilderCache.get();
                sb6.append("Unsupported extra type: [");
                sb6.append(type4);
                sb6.append(']');
                String strRelease6 = StringBuilderCache.release(sb6);
                strRelease6.toString();
                throw new IllegalStateException(strRelease6);
            }
            StringBuilder sb7 = StringBuilderCache.get();
            sb7.append("Response type [");
            sb7.append(cls7);
            sb7.append("] is not supported");
            String strRelease7 = StringBuilderCache.release(sb7);
            strRelease7.toString();
            throw new IllegalStateException(strRelease7);
        }
        try {
            Set of = SetsKt__SetsKt.setOf((Object[]) new Class[]{C19759312Cm.class, C12J1.class});
            Set of2 = SetsKt__SetsKt.setOf((Object[]) new Class[]{C19759412Cn.class, C12J3.class});
            if (CollectionsKt___CollectionsKt.contains(of2, parameterizedType.getRawType())) {
                Type rawType4 = parameterizedType.getRawType();
                Intrinsics.checkNotNull(rawType4, "null cannot be cast to non-null type java.lang.Class<*>");
                Type type5 = parameterizedType.getActualTypeArguments()[0];
                Intrinsics.checkNotNull(type5, "null cannot be cast to non-null type java.lang.Class<*>");
                C19782812Ln c19782812Ln2 = new C19782812Ln((Class) rawType4, (Class) type5, -1, true);
                Type rawType5 = parameterizedType.getRawType();
                Intrinsics.checkNotNull(rawType5, "null cannot be cast to non-null type java.lang.Class<*>");
                objCreateFailure = new Pair(c19782812Ln2, new C19782812Ln((Class) rawType5, Extra.class, -1, true));
            } else if (CollectionsKt___CollectionsKt.contains(of, parameterizedType.getRawType())) {
                Type rawType6 = parameterizedType.getRawType();
                Intrinsics.checkNotNull(rawType6, "null cannot be cast to non-null type java.lang.Class<*>");
                Type type6 = parameterizedType.getActualTypeArguments()[0];
                Intrinsics.checkNotNull(type6, "null cannot be cast to non-null type java.lang.Class<*>");
                C19782812Ln c19782812Ln3 = new C19782812Ln((Class) rawType6, (Class) type6, -1, true);
                Type rawType7 = parameterizedType.getRawType();
                Intrinsics.checkNotNull(rawType7, "null cannot be cast to non-null type java.lang.Class<*>");
                Type type7 = parameterizedType.getActualTypeArguments()[1];
                Intrinsics.checkNotNull(type7, "null cannot be cast to non-null type java.lang.Class<*>");
                objCreateFailure = new Pair(c19782812Ln3, new C19782812Ln((Class) rawType7, (Class) type7, -1, true));
            } else {
                C19782812Ln c19782812LnLJFF4 = LJFF(parameterizedType, SetsKt___SetsKt.plus(of, (Iterable) of2), 0);
                c19782812LnLJFF4.LIZ();
                if (of.contains(c19782812LnLJFF4.LIZ)) {
                    c19782812Ln = LJFF(parameterizedType, SetsKt___SetsKt.plus(of, (Iterable) of2), 1);
                    c19782812Ln.LIZ();
                } else {
                    c19782812Ln = new C19782812Ln(c19782812LnLJFF4.LIZ, Extra.class, -1, true);
                }
                objCreateFailure = new Pair(c19782812LnLJFF4, c19782812Ln);
            }
            Result.m1866constructorimpl(objCreateFailure);
        } catch (Throwable th) {
            CatcherTrace.reportThrowable(th, "c.b.a.g.com.n.biz.im.fac.mul37", "res5dandextyp3", "java/lang/Throwable", ProfileManager.VERSION);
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
        final C19782812Ln c19782812Ln4 = (C19782812Ln) pair3.getFirst();
        final C19782812Ln c19782812Ln5 = (C19782812Ln) pair3.getSecond();
        Type rawType8 = parameterizedType.getRawType();
        if ((rawType8 instanceof Class) && (cls = (Class) rawType8) != null) {
            return new Converter() { // from class: X.12LX
                /* JADX WARN: Removed duplicated region for block: B:143:0x038b  */
                /* JADX WARN: Removed duplicated region for block: B:155:0x03e6  */
                /* JADX WARN: Removed duplicated region for block: B:189:0x01d5 A[SYNTHETIC] */
                /* JADX WARN: Removed duplicated region for block: B:190:0x0272 A[SYNTHETIC] */
                /* JADX WARN: Removed duplicated region for block: B:193:0x0248 A[SYNTHETIC] */
                /* JADX WARN: Removed duplicated region for block: B:195:? A[RETURN, SYNTHETIC] */
                /* JADX WARN: Removed duplicated region for block: B:85:0x01d2  */
                /* JADX WARN: Type inference failed for: r0v17, types: [R extends com.bytedance.android.gamecp.host_api.model.network.Extra, com.bytedance.android.gamecp.host_api.model.network.Extra] */
                /* JADX WARN: Type inference failed for: r0v35, types: [R extends com.bytedance.android.gamecp.host_api.model.network.Extra, com.bytedance.android.gamecp.host_api.model.network.Extra] */
                /* JADX WARN: Type inference failed for: r12v7, types: [T, java.util.ArrayList] */
                /* JADX WARN: Type inference failed for: r14v0, types: [T, java.util.ArrayList] */
                /* JADX WARN: Type inference failed for: r2v10, types: [R extends com.bytedance.android.gamecp.host_api.model.network.Extra, com.bytedance.android.gamecp.host_api.model.network.Extra] */
                /* JADX WARN: Type inference failed for: r2v28, types: [R extends com.bytedance.android.gamecp.host_api.model.network.Extra, com.bytedance.android.gamecp.host_api.model.network.Extra] */
                @Override // com.bytedance.retrofit2.Converter
                /*
                    Code decompiled incorrectly, please refer to instructions dump.
                    To view partially-correct add '--show-bad-code' argument
                */
                public final java.lang.Object convert(java.lang.Object r18) throws java.lang.IllegalAccessException, java.lang.InstantiationException, java.io.IOException {
                    /*
                        Method dump skipped, instructions count: 1072
                        To view this dump add '--comments-level debug' option
                    */
                    throw new UnsupportedOperationException("Method not decompiled: X.C12LX.convert(java.lang.Object):java.lang.Object");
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

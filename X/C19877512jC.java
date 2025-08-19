package X;

import com.bytedance.android.live.base.UplinkService;
import com.bytedance.common.profilesdk.ProfileManager;
import com.bytedance.memoryx.StringBuilderCache;
import com.bytedance.qss.common.catcher.CatcherTrace;
import com.bytedance.retrofit2.CallAdapter;
import com.bytedance.retrofit2.Converter;
import com.bytedance.retrofit2.Retrofit;
import com.bytedance.retrofit2.client.Header;
import com.bytedance.retrofit2.http.Body;
import com.bytedance.retrofit2.http.Field;
import com.bytedance.retrofit2.http.FieldMap;
import com.bytedance.retrofit2.http.FormUrlEncoded;
import com.bytedance.retrofit2.http.GET;
import com.bytedance.retrofit2.http.Headers;
import com.bytedance.retrofit2.http.POST;
import com.bytedance.retrofit2.http.Path;
import com.bytedance.retrofit2.http.Query;
import com.bytedance.retrofit2.http.QueryMap;
import com.bytedance.retrofit2.http.Url;
import com.bytedance.retrofit2.mime.TypedOutput;
import io.reactivex.Observable;
import java.io.UnsupportedEncodingException;
import java.lang.annotation.Annotation;
import java.lang.reflect.Array;
import java.lang.reflect.Method;
import java.lang.reflect.ParameterizedType;
import java.lang.reflect.Type;
import java.net.URI;
import java.util.ArrayList;
import java.util.Iterator;
import java.util.LinkedHashSet;
import java.util.List;
import java.util.Map;
import java.util.regex.Matcher;
import okhttp3.MediaType;
import okhttp3.RequestBody;
import okio.Buffer;

/* renamed from: X.12jC, reason: invalid class name and case insensitive filesystem */
/* loaded from: classes35.dex */
public final class C19877512jC<T> {
    public final Retrofit LIZ;
    public final Method LIZIZ;
    public final Annotation[] LIZJ;
    public final Annotation[][] LIZLLL;
    public final Type[] LJ;
    public CallAdapter<?, ?> LJFF;
    public Type LJI;
    public boolean LJII;
    public boolean LJIIIIZZ;
    public boolean LJIIIZ;
    public boolean LJIIJ;
    public String LJIIJJI;
    public boolean LJIIL;
    public boolean LJIILIIL;
    public String LJIILJJIL;
    public AbstractC1291580jbd<?>[] LJIILL;
    public long LJIILLIIL;
    public boolean LJIIZILJ;
    public List<Header> LJIJ;
    public String LJIJI;

    /* JADX WARN: Multi-variable type inference failed */
    /* JADX WARN: Type inference failed for: r7v10 */
    /* JADX WARN: Type inference failed for: r7v11 */
    public final C12Z5 LIZ() {
        C1291530jbY c1291530jbY;
        Type genericReturnType = this.LIZIZ.getGenericReturnType();
        int i = 1;
        int i2 = 0;
        if (!C19882212jx.LJFF(genericReturnType)) {
            if (genericReturnType != Void.TYPE) {
                if (C19882212jx.LJ(genericReturnType) == Observable.class) {
                    try {
                        CallAdapter<?, ?> callAdapter = this.LIZ.callAdapter(genericReturnType, this.LIZIZ.getAnnotations());
                        this.LJFF = callAdapter;
                        this.LJI = callAdapter.responseType();
                        for (Annotation annotation : this.LIZJ) {
                            if (annotation instanceof GET) {
                                LJ("GET", ((GET) annotation).value(), false);
                            } else if (annotation instanceof POST) {
                                LJ("POST", ((POST) annotation).value(), true);
                            } else if (annotation instanceof FormUrlEncoded) {
                                this.LJIILIIL = true;
                            } else if (annotation instanceof UplinkService) {
                                this.LJIILLIIL = ((UplinkService) annotation).value();
                                this.LJIIZILJ = true;
                            } else if (annotation instanceof Headers) {
                                String[] strArrValue = ((Headers) annotation).value();
                                if (strArrValue.length != 0) {
                                    ArrayList arrayList = new ArrayList();
                                    for (String str : strArrValue) {
                                        int iIndexOf = str.indexOf(58);
                                        if (iIndexOf != -1 && iIndexOf != 0 && iIndexOf != str.length() - 1) {
                                            String strSubstring = str.substring(0, iIndexOf);
                                            String strTrim = str.substring(iIndexOf + 1).trim();
                                            if ("Content-Type".equalsIgnoreCase(strSubstring)) {
                                                this.LJIJI = strTrim;
                                            } else {
                                                arrayList.add(new Header(strSubstring, strTrim));
                                            }
                                        } else {
                                            throw LIZIZ("@Headers value must be in the form \"Name: Value\". Found: \"%s\"", null, str);
                                        }
                                    }
                                    this.LJIJ = arrayList;
                                } else {
                                    throw LIZIZ("@Headers annotation is empty.", null, new Object[0]);
                                }
                            } else {
                                throw LIZJ(annotation.toString(), new Object[0]);
                            }
                        }
                        if (this.LJIIZILJ) {
                            if (this.LJIIJJI != null) {
                                if (!this.LJIIL && this.LJIILIIL) {
                                    throw LIZIZ("FormUrlEncoded can only be specified on HTTP methods with request body (e.g., @POST).", null, new Object[0]);
                                }
                                int length = this.LIZLLL.length;
                                this.LJIILL = new AbstractC1291580jbd[length];
                                int i3 = 0;
                                while (i3 < length) {
                                    Type type = this.LJ[i3];
                                    if (!C19882212jx.LJFF(type)) {
                                        Annotation[] annotationArr = this.LIZLLL[i3];
                                        if (annotationArr != null) {
                                            AbstractC1291580jbd<?>[] abstractC1291580jbdArr = this.LJIILL;
                                            int length2 = annotationArr.length;
                                            int i4 = 0;
                                            AbstractC1291580jbd<?> abstractC1291580jbd = null;
                                            int i5 = i;
                                            while (i4 < length2) {
                                                Annotation annotation2 = annotationArr[i4];
                                                if (annotation2 instanceof Url) {
                                                    if (!this.LJIIJ) {
                                                        if (!this.LJIIIZ) {
                                                            if (this.LJIILJJIL == null) {
                                                                this.LJIIJ = i5;
                                                                if (type == String.class || type == URI.class || ((type instanceof Class) && "android.net.Uri".equals(((Class) type).getName()))) {
                                                                    c1291530jbY = (AbstractC1291580jbd<Map<String, T>>) new AbstractC1291580jbd<Object>() { // from class: X.0jbh
                                                                        @Override // X.AbstractC1291580jbd
                                                                        public final void LIZ(C1291640jbj c1291640jbj, Object obj) {
                                                                            String string = obj.toString();
                                                                            if (string != null) {
                                                                                string.toString();
                                                                                c1291640jbj.LIZ = string;
                                                                                return;
                                                                            }
                                                                            throw new NullPointerException("@Url parameter is null.");
                                                                        }
                                                                    };
                                                                } else {
                                                                    throw LIZLLL(i3, "@Url must be String, java.net.URI, or android.net.Uri type.", new Object[0]);
                                                                }
                                                            } else {
                                                                Object[] objArr = new Object[i5];
                                                                objArr[0] = this.LJIIJJI;
                                                                throw LIZLLL(i3, "@Url cannot be used with @%s URL", objArr);
                                                            }
                                                        } else {
                                                            throw LIZLLL(i3, "A @Url parameter must not come after a @Query", new Object[0]);
                                                        }
                                                    } else {
                                                        throw LIZLLL(i3, "Multiple @Url method annotations found.", new Object[0]);
                                                    }
                                                } else if (!(annotation2 instanceof Path)) {
                                                    if (annotation2 instanceof Query) {
                                                        Query query = (Query) annotation2;
                                                        final String strValue = query.value();
                                                        final boolean zEncode = query.encode();
                                                        Class<?> clsLJ = C19882212jx.LJ(type);
                                                        this.LJIIIZ = true;
                                                        if (Iterable.class.isAssignableFrom(clsLJ)) {
                                                            if (type instanceof ParameterizedType) {
                                                                final Converter<T, String> converterStringConverter = this.LIZ.stringConverter(C19882212jx.LIZLLL(0, (ParameterizedType) type), annotationArr);
                                                                final AbstractC1291580jbd<T> abstractC1291580jbd2 = new AbstractC1291580jbd<T>(strValue, converterStringConverter, zEncode) { // from class: X.0jbb
                                                                    public final String LIZ;
                                                                    public final Converter<T, String> LIZIZ;
                                                                    public final boolean LIZJ;

                                                                    @Override // X.AbstractC1291580jbd
                                                                    public final void LIZ(C1291640jbj c1291640jbj, T t2) throws UnsupportedEncodingException {
                                                                        if (t2 == null) {
                                                                            return;
                                                                        }
                                                                        c1291640jbj.LIZJ(this.LIZ, this.LIZIZ.convert(t2), this.LIZJ);
                                                                    }

                                                                    {
                                                                        if (strValue != null) {
                                                                            this.LIZ = strValue;
                                                                            this.LIZIZ = converterStringConverter;
                                                                            this.LIZJ = zEncode;
                                                                            return;
                                                                        }
                                                                        throw new NullPointerException("name == null");
                                                                    }
                                                                };
                                                                c1291530jbY = (AbstractC1291580jbd<Map<String, T>>) new AbstractC1291580jbd<Iterable<Object>>() { // from class: X.0jbf
                                                                    @Override // X.AbstractC1291580jbd
                                                                    public final void LIZ(C1291640jbj c1291640jbj, Iterable<Object> iterable) {
                                                                        Iterable<Object> iterable2 = iterable;
                                                                        if (iterable2 != null) {
                                                                            Iterator<Object> it = iterable2.iterator();
                                                                            while (it.hasNext()) {
                                                                                abstractC1291580jbd2.LIZ(c1291640jbj, it.next());
                                                                            }
                                                                        }
                                                                    }
                                                                };
                                                            } else {
                                                                StringBuilder sb = StringBuilderCache.get();
                                                                sb.append(clsLJ.getSimpleName());
                                                                sb.append(" must include generic type (e.g., ");
                                                                sb.append(clsLJ.getSimpleName());
                                                                sb.append("<String>)");
                                                                throw LIZLLL(i3, StringBuilderCache.release(sb), new Object[0]);
                                                            }
                                                        } else if (clsLJ.isArray()) {
                                                            final Converter<T, String> converterStringConverter2 = this.LIZ.stringConverter(C12Z5.LIZ(clsLJ.getComponentType()), annotationArr);
                                                            final AbstractC1291580jbd<T> abstractC1291580jbd3 = new AbstractC1291580jbd<T>(strValue, converterStringConverter2, zEncode) { // from class: X.0jbb
                                                                public final String LIZ;
                                                                public final Converter<T, String> LIZIZ;
                                                                public final boolean LIZJ;

                                                                @Override // X.AbstractC1291580jbd
                                                                public final void LIZ(C1291640jbj c1291640jbj, T t2) throws UnsupportedEncodingException {
                                                                    if (t2 == null) {
                                                                        return;
                                                                    }
                                                                    c1291640jbj.LIZJ(this.LIZ, this.LIZIZ.convert(t2), this.LIZJ);
                                                                }

                                                                {
                                                                    if (strValue != null) {
                                                                        this.LIZ = strValue;
                                                                        this.LIZIZ = converterStringConverter2;
                                                                        this.LIZJ = zEncode;
                                                                        return;
                                                                    }
                                                                    throw new NullPointerException("name == null");
                                                                }
                                                            };
                                                            c1291530jbY = (AbstractC1291580jbd<Map<String, T>>) new AbstractC1291580jbd<Object>() { // from class: X.0jbg
                                                                @Override // X.AbstractC1291580jbd
                                                                public final void LIZ(C1291640jbj c1291640jbj, Object obj) {
                                                                    if (obj == null) {
                                                                        return;
                                                                    }
                                                                    int length3 = Array.getLength(obj);
                                                                    for (int i6 = 0; i6 < length3; i6++) {
                                                                        abstractC1291580jbd3.LIZ(c1291640jbj, Array.get(obj, i6));
                                                                    }
                                                                }
                                                            };
                                                        } else {
                                                            final Converter<T, String> converterStringConverter3 = this.LIZ.stringConverter(type, annotationArr);
                                                            c1291530jbY = new AbstractC1291580jbd<T>(strValue, converterStringConverter3, zEncode) { // from class: X.0jbb
                                                                public final String LIZ;
                                                                public final Converter<T, String> LIZIZ;
                                                                public final boolean LIZJ;

                                                                @Override // X.AbstractC1291580jbd
                                                                public final void LIZ(C1291640jbj c1291640jbj, T t2) throws UnsupportedEncodingException {
                                                                    if (t2 == null) {
                                                                        return;
                                                                    }
                                                                    c1291640jbj.LIZJ(this.LIZ, this.LIZIZ.convert(t2), this.LIZJ);
                                                                }

                                                                {
                                                                    if (strValue != null) {
                                                                        this.LIZ = strValue;
                                                                        this.LIZIZ = converterStringConverter3;
                                                                        this.LIZJ = zEncode;
                                                                        return;
                                                                    }
                                                                    throw new NullPointerException("name == null");
                                                                }
                                                            };
                                                        }
                                                    } else if (annotation2 instanceof QueryMap) {
                                                        Class<?> clsLJ2 = C19882212jx.LJ(type);
                                                        if (Map.class.isAssignableFrom(clsLJ2)) {
                                                            if (Map.class.isAssignableFrom(clsLJ2)) {
                                                                Type typeLJI = C19882212jx.LJI(type, clsLJ2, C19882212jx.LIZJ(type, clsLJ2, Map.class));
                                                                if (typeLJI instanceof ParameterizedType) {
                                                                    ParameterizedType parameterizedType = (ParameterizedType) typeLJI;
                                                                    Type typeLIZLLL = C19882212jx.LIZLLL(0, parameterizedType);
                                                                    if (String.class == typeLIZLLL) {
                                                                        final Converter<T, String> converterStringConverter4 = this.LIZ.stringConverter(C19882212jx.LIZLLL(1, parameterizedType), annotationArr);
                                                                        final boolean zEncode2 = ((QueryMap) annotation2).encode();
                                                                        c1291530jbY = new AbstractC1291580jbd<Map<String, T>>(converterStringConverter4, zEncode2) { // from class: X.0jbc
                                                                            public final Converter<T, String> LIZ;
                                                                            public final boolean LIZIZ;

                                                                            {
                                                                                this.LIZ = converterStringConverter4;
                                                                                this.LIZIZ = zEncode2;
                                                                            }

                                                                            @Override // X.AbstractC1291580jbd
                                                                            public final void LIZ(C1291640jbj c1291640jbj, Object obj) throws UnsupportedEncodingException {
                                                                                Map map = (Map) obj;
                                                                                if (map != null) {
                                                                                    for (Map.Entry entry : map.entrySet()) {
                                                                                        String str2 = (String) entry.getKey();
                                                                                        if (str2 != null) {
                                                                                            Object value = entry.getValue();
                                                                                            if (value != null) {
                                                                                                c1291640jbj.LIZJ(str2, (String) this.LIZ.convert(value), this.LIZIZ);
                                                                                            }
                                                                                        } else {
                                                                                            throw new IllegalArgumentException("Query map contained null key.");
                                                                                        }
                                                                                    }
                                                                                }
                                                                            }
                                                                        };
                                                                    } else {
                                                                        StringBuilder sb2 = StringBuilderCache.get();
                                                                        sb2.append("@QueryMap keys must be of type String: ");
                                                                        sb2.append(typeLIZLLL);
                                                                        throw LIZLLL(i3, StringBuilderCache.release(sb2), new Object[0]);
                                                                    }
                                                                } else {
                                                                    throw LIZLLL(i3, "Map must include generic types (e.g., Map<String, String>)", new Object[0]);
                                                                }
                                                            } else {
                                                                throw new IllegalArgumentException();
                                                            }
                                                        } else {
                                                            throw LIZLLL(i3, "@QueryMap parameter type must be Map.", new Object[0]);
                                                        }
                                                    } else if (annotation2 instanceof com.bytedance.retrofit2.http.Header) {
                                                        final String strValue2 = ((com.bytedance.retrofit2.http.Header) annotation2).value();
                                                        Class<?> clsLJ3 = C19882212jx.LJ(type);
                                                        if (Iterable.class.isAssignableFrom(clsLJ3)) {
                                                            if (type instanceof ParameterizedType) {
                                                                final Converter<T, String> converterStringConverter5 = this.LIZ.stringConverter(C19882212jx.LIZLLL(0, (ParameterizedType) type), annotationArr);
                                                                final AbstractC1291580jbd<T> abstractC1291580jbd4 = new AbstractC1291580jbd<T>(strValue2, converterStringConverter5) { // from class: X.0jbe
                                                                    public final String LIZ;
                                                                    public final Converter<T, String> LIZIZ;

                                                                    {
                                                                        this.LIZ = strValue2;
                                                                        this.LIZIZ = converterStringConverter5;
                                                                    }

                                                                    @Override // X.AbstractC1291580jbd
                                                                    public final void LIZ(C1291640jbj c1291640jbj, T t2) {
                                                                        String str2 = this.LIZ;
                                                                        if (str2 != null && t2 != null) {
                                                                            c1291640jbj.LIZIZ(str2, this.LIZIZ.convert(t2));
                                                                        }
                                                                    }
                                                                };
                                                                c1291530jbY = (AbstractC1291580jbd<Map<String, T>>) new AbstractC1291580jbd<Iterable<Object>>() { // from class: X.0jbf
                                                                    @Override // X.AbstractC1291580jbd
                                                                    public final void LIZ(C1291640jbj c1291640jbj, Iterable<Object> iterable) {
                                                                        Iterable<Object> iterable2 = iterable;
                                                                        if (iterable2 != null) {
                                                                            Iterator<Object> it = iterable2.iterator();
                                                                            while (it.hasNext()) {
                                                                                abstractC1291580jbd4.LIZ(c1291640jbj, it.next());
                                                                            }
                                                                        }
                                                                    }
                                                                };
                                                            } else {
                                                                StringBuilder sb3 = StringBuilderCache.get();
                                                                sb3.append(clsLJ3.getSimpleName());
                                                                sb3.append(" must include generic type (e.g., ");
                                                                sb3.append(clsLJ3.getSimpleName());
                                                                sb3.append("<String>)");
                                                                throw LIZLLL(i3, StringBuilderCache.release(sb3), new Object[0]);
                                                            }
                                                        } else if (clsLJ3.isArray()) {
                                                            final Converter<T, String> converterStringConverter6 = this.LIZ.stringConverter(C12Z5.LIZ(clsLJ3.getComponentType()), annotationArr);
                                                            final AbstractC1291580jbd<T> abstractC1291580jbd5 = new AbstractC1291580jbd<T>(strValue2, converterStringConverter6) { // from class: X.0jbe
                                                                public final String LIZ;
                                                                public final Converter<T, String> LIZIZ;

                                                                {
                                                                    this.LIZ = strValue2;
                                                                    this.LIZIZ = converterStringConverter6;
                                                                }

                                                                @Override // X.AbstractC1291580jbd
                                                                public final void LIZ(C1291640jbj c1291640jbj, T t2) {
                                                                    String str2 = this.LIZ;
                                                                    if (str2 != null && t2 != null) {
                                                                        c1291640jbj.LIZIZ(str2, this.LIZIZ.convert(t2));
                                                                    }
                                                                }
                                                            };
                                                            c1291530jbY = (AbstractC1291580jbd<Map<String, T>>) new AbstractC1291580jbd<Object>() { // from class: X.0jbg
                                                                @Override // X.AbstractC1291580jbd
                                                                public final void LIZ(C1291640jbj c1291640jbj, Object obj) {
                                                                    if (obj == null) {
                                                                        return;
                                                                    }
                                                                    int length3 = Array.getLength(obj);
                                                                    for (int i6 = 0; i6 < length3; i6++) {
                                                                        abstractC1291580jbd5.LIZ(c1291640jbj, Array.get(obj, i6));
                                                                    }
                                                                }
                                                            };
                                                        } else {
                                                            final Converter<T, String> converterStringConverter7 = this.LIZ.stringConverter(type, annotationArr);
                                                            c1291530jbY = new AbstractC1291580jbd<T>(strValue2, converterStringConverter7) { // from class: X.0jbe
                                                                public final String LIZ;
                                                                public final Converter<T, String> LIZIZ;

                                                                {
                                                                    this.LIZ = strValue2;
                                                                    this.LIZIZ = converterStringConverter7;
                                                                }

                                                                @Override // X.AbstractC1291580jbd
                                                                public final void LIZ(C1291640jbj c1291640jbj, T t2) {
                                                                    String str2 = this.LIZ;
                                                                    if (str2 != null && t2 != null) {
                                                                        c1291640jbj.LIZIZ(str2, this.LIZIZ.convert(t2));
                                                                    }
                                                                }
                                                            };
                                                        }
                                                    } else if (annotation2 instanceof Field) {
                                                        if (this.LJIILIIL) {
                                                            Field field = (Field) annotation2;
                                                            final String strValue3 = field.value();
                                                            final boolean zEncode3 = field.encode();
                                                            this.LJII = true;
                                                            Class<?> clsLJ4 = C19882212jx.LJ(type);
                                                            if (Iterable.class.isAssignableFrom(clsLJ4)) {
                                                                if (type instanceof ParameterizedType) {
                                                                    final Converter<T, String> converterStringConverter8 = this.LIZ.stringConverter(C19882212jx.LIZLLL(0, (ParameterizedType) type), annotationArr);
                                                                    final AbstractC1291580jbd<T> abstractC1291580jbd6 = new AbstractC1291580jbd<T>(strValue3, converterStringConverter8, zEncode3) { // from class: X.0jba
                                                                        public final String LIZ;
                                                                        public final Converter<T, String> LIZIZ;
                                                                        public final boolean LIZJ;

                                                                        @Override // X.AbstractC1291580jbd
                                                                        public final void LIZ(C1291640jbj c1291640jbj, T t2) throws UnsupportedEncodingException {
                                                                            if (t2 == null) {
                                                                                return;
                                                                            }
                                                                            c1291640jbj.LIZ(this.LIZ, this.LIZIZ.convert(t2), this.LIZJ);
                                                                        }

                                                                        {
                                                                            if (strValue3 != null) {
                                                                                this.LIZ = strValue3;
                                                                                this.LIZIZ = converterStringConverter8;
                                                                                this.LIZJ = zEncode3;
                                                                                return;
                                                                            }
                                                                            throw new NullPointerException("name == null");
                                                                        }
                                                                    };
                                                                    c1291530jbY = (AbstractC1291580jbd<Map<String, T>>) new AbstractC1291580jbd<Iterable<Object>>() { // from class: X.0jbf
                                                                        @Override // X.AbstractC1291580jbd
                                                                        public final void LIZ(C1291640jbj c1291640jbj, Iterable<Object> iterable) {
                                                                            Iterable<Object> iterable2 = iterable;
                                                                            if (iterable2 != null) {
                                                                                Iterator<Object> it = iterable2.iterator();
                                                                                while (it.hasNext()) {
                                                                                    abstractC1291580jbd6.LIZ(c1291640jbj, it.next());
                                                                                }
                                                                            }
                                                                        }
                                                                    };
                                                                } else {
                                                                    StringBuilder sb4 = StringBuilderCache.get();
                                                                    sb4.append(clsLJ4.getSimpleName());
                                                                    sb4.append(" must include generic type (e.g., ");
                                                                    sb4.append(clsLJ4.getSimpleName());
                                                                    sb4.append("<String>)");
                                                                    throw LIZLLL(i3, StringBuilderCache.release(sb4), new Object[0]);
                                                                }
                                                            } else if (clsLJ4.isArray()) {
                                                                final Converter<T, String> converterStringConverter9 = this.LIZ.stringConverter(C12Z5.LIZ(clsLJ4.getComponentType()), annotationArr);
                                                                final AbstractC1291580jbd<T> abstractC1291580jbd7 = new AbstractC1291580jbd<T>(strValue3, converterStringConverter9, zEncode3) { // from class: X.0jba
                                                                    public final String LIZ;
                                                                    public final Converter<T, String> LIZIZ;
                                                                    public final boolean LIZJ;

                                                                    @Override // X.AbstractC1291580jbd
                                                                    public final void LIZ(C1291640jbj c1291640jbj, T t2) throws UnsupportedEncodingException {
                                                                        if (t2 == null) {
                                                                            return;
                                                                        }
                                                                        c1291640jbj.LIZ(this.LIZ, this.LIZIZ.convert(t2), this.LIZJ);
                                                                    }

                                                                    {
                                                                        if (strValue3 != null) {
                                                                            this.LIZ = strValue3;
                                                                            this.LIZIZ = converterStringConverter9;
                                                                            this.LIZJ = zEncode3;
                                                                            return;
                                                                        }
                                                                        throw new NullPointerException("name == null");
                                                                    }
                                                                };
                                                                c1291530jbY = (AbstractC1291580jbd<Map<String, T>>) new AbstractC1291580jbd<Object>() { // from class: X.0jbg
                                                                    @Override // X.AbstractC1291580jbd
                                                                    public final void LIZ(C1291640jbj c1291640jbj, Object obj) {
                                                                        if (obj == null) {
                                                                            return;
                                                                        }
                                                                        int length3 = Array.getLength(obj);
                                                                        for (int i6 = 0; i6 < length3; i6++) {
                                                                            abstractC1291580jbd7.LIZ(c1291640jbj, Array.get(obj, i6));
                                                                        }
                                                                    }
                                                                };
                                                            } else {
                                                                final Converter<T, String> converterStringConverter10 = this.LIZ.stringConverter(type, annotationArr);
                                                                c1291530jbY = new AbstractC1291580jbd<T>(strValue3, converterStringConverter10, zEncode3) { // from class: X.0jba
                                                                    public final String LIZ;
                                                                    public final Converter<T, String> LIZIZ;
                                                                    public final boolean LIZJ;

                                                                    @Override // X.AbstractC1291580jbd
                                                                    public final void LIZ(C1291640jbj c1291640jbj, T t2) throws UnsupportedEncodingException {
                                                                        if (t2 == null) {
                                                                            return;
                                                                        }
                                                                        c1291640jbj.LIZ(this.LIZ, this.LIZIZ.convert(t2), this.LIZJ);
                                                                    }

                                                                    {
                                                                        if (strValue3 != null) {
                                                                            this.LIZ = strValue3;
                                                                            this.LIZIZ = converterStringConverter10;
                                                                            this.LIZJ = zEncode3;
                                                                            return;
                                                                        }
                                                                        throw new NullPointerException("name == null");
                                                                    }
                                                                };
                                                            }
                                                        } else {
                                                            throw LIZLLL(i3, "@Field parameters can only be used with form encoding.", new Object[0]);
                                                        }
                                                    } else if (annotation2 instanceof FieldMap) {
                                                        if (this.LJIILIIL) {
                                                            Class<?> clsLJ5 = C19882212jx.LJ(type);
                                                            if (Map.class.isAssignableFrom(clsLJ5)) {
                                                                if (Map.class.isAssignableFrom(clsLJ5)) {
                                                                    Type typeLJI2 = C19882212jx.LJI(type, clsLJ5, C19882212jx.LIZJ(type, clsLJ5, Map.class));
                                                                    if (typeLJI2 instanceof ParameterizedType) {
                                                                        ParameterizedType parameterizedType2 = (ParameterizedType) typeLJI2;
                                                                        Type typeLIZLLL2 = C19882212jx.LIZLLL(0, parameterizedType2);
                                                                        if (String.class == typeLIZLLL2) {
                                                                            final Converter<T, String> converterStringConverter11 = this.LIZ.stringConverter(C19882212jx.LIZLLL(1, parameterizedType2), annotationArr);
                                                                            this.LJII = true;
                                                                            final boolean zEncode4 = ((FieldMap) annotation2).encode();
                                                                            c1291530jbY = new AbstractC1291580jbd<Map<String, T>>(converterStringConverter11, zEncode4) { // from class: X.0jbi
                                                                                public final Converter<T, String> LIZ;
                                                                                public final boolean LIZIZ;

                                                                                {
                                                                                    this.LIZ = converterStringConverter11;
                                                                                    this.LIZIZ = zEncode4;
                                                                                }

                                                                                @Override // X.AbstractC1291580jbd
                                                                                public final void LIZ(C1291640jbj c1291640jbj, Object obj) throws UnsupportedEncodingException {
                                                                                    Map map = (Map) obj;
                                                                                    if (map != null) {
                                                                                        for (Map.Entry entry : map.entrySet()) {
                                                                                            String str2 = (String) entry.getKey();
                                                                                            if (str2 != null) {
                                                                                                Object value = entry.getValue();
                                                                                                if (value != null) {
                                                                                                    c1291640jbj.LIZ(str2, (String) this.LIZ.convert(value), this.LIZIZ);
                                                                                                } else {
                                                                                                    StringBuilder sb5 = StringBuilderCache.get();
                                                                                                    sb5.append("Field map contained null value for key '");
                                                                                                    sb5.append(str2);
                                                                                                    sb5.append("'.");
                                                                                                    throw new IllegalArgumentException(StringBuilderCache.release(sb5));
                                                                                                }
                                                                                            } else {
                                                                                                throw new IllegalArgumentException("Field map contained null key.");
                                                                                            }
                                                                                        }
                                                                                        return;
                                                                                    }
                                                                                    throw new IllegalArgumentException("Field map was null.");
                                                                                }
                                                                            };
                                                                        } else {
                                                                            StringBuilder sb5 = StringBuilderCache.get();
                                                                            sb5.append("@FieldMap keys must be of type String: ");
                                                                            sb5.append(typeLIZLLL2);
                                                                            throw LIZLLL(i3, StringBuilderCache.release(sb5), new Object[0]);
                                                                        }
                                                                    } else {
                                                                        throw LIZLLL(i3, "Map must include generic types (e.g., Map<String, String>)", new Object[0]);
                                                                    }
                                                                } else {
                                                                    throw new IllegalArgumentException();
                                                                }
                                                            } else {
                                                                throw LIZLLL(i3, "@FieldMap parameter type must be Map.", new Object[0]);
                                                            }
                                                        } else {
                                                            throw LIZLLL(i3, "@FieldMap parameters can only be used with form encoding.", new Object[0]);
                                                        }
                                                    } else if (annotation2 instanceof Body) {
                                                        if (!this.LJIILIIL) {
                                                            if (!this.LJIIIIZZ) {
                                                                if (RequestBody.class.isAssignableFrom(C19882212jx.LJ(type))) {
                                                                    c1291530jbY = (AbstractC1291580jbd<Map<String, T>>) new AbstractC1291580jbd<RequestBody>() { // from class: X.0jbZ
                                                                        @Override // X.AbstractC1291580jbd
                                                                        public final void LIZ(final C1291640jbj c1291640jbj, RequestBody requestBody) {
                                                                            final RequestBody requestBody2 = requestBody;
                                                                            c1291640jbj.LJI = new C12Z8() { // from class: X.0jbX
                                                                                @Override // X.C12Z8
                                                                                public final byte[] encode() {
                                                                                    RequestBody requestBody3 = requestBody2;
                                                                                    C1291640jbj c1291640jbj2 = c1291640jbj;
                                                                                    try {
                                                                                        Buffer buffer = new Buffer();
                                                                                        try {
                                                                                            MediaType mediaTypeContentType = requestBody3.contentType();
                                                                                            if (mediaTypeContentType != null) {
                                                                                                c1291640jbj2.LIZJ = mediaTypeContentType.toString();
                                                                                            }
                                                                                            requestBody3.writeTo(buffer);
                                                                                            byte[] byteArray = buffer.readByteArray();
                                                                                            buffer.close();
                                                                                            return byteArray;
                                                                                        } finally {
                                                                                        }
                                                                                    } catch (Exception e) {
                                                                                        CatcherTrace.reportThrowable(e, "c.b.a.li.int.se.upl3.ParameterHandler$RequestBodyHandler", "lam50", "java/lang/Exception", ProfileManager.VERSION);
                                                                                        throw new RuntimeException("Unable to convert " + requestBody3 + " to TypedOutput", e);
                                                                                    }
                                                                                }
                                                                            };
                                                                        }
                                                                    };
                                                                    this.LJIIIIZZ = true;
                                                                } else {
                                                                    try {
                                                                        Converter<T, TypedOutput> converterRequestBodyConverter = this.LIZ.requestBodyConverter(type, annotationArr, this.LIZJ);
                                                                        this.LJIIIIZZ = true;
                                                                        c1291530jbY = new C1291530jbY(converterRequestBodyConverter, type);
                                                                    } catch (RuntimeException e) {
                                                                        CatcherTrace.reportThrowable(e, "c.b.a.li.int.se.upl3.ServiceMethod$Builder", "parseParameterAnnotation", "java/lang/RuntimeException", ProfileManager.VERSION);
                                                                        Object[] objArr2 = {type};
                                                                        StringBuilder sb6 = StringBuilderCache.get();
                                                                        sb6.append("Unable to create @Body converter for %s");
                                                                        sb6.append(" (parameter #");
                                                                        sb6.append(i3 + 1);
                                                                        sb6.append(")");
                                                                        throw LIZIZ(StringBuilderCache.release(sb6), e, objArr2);
                                                                    }
                                                                }
                                                            } else {
                                                                throw LIZLLL(i3, "Multiple @Body method annotations found.", new Object[0]);
                                                            }
                                                        } else {
                                                            throw LIZLLL(i3, "@Body parameters cannot be used with form or multi-part encoding.", new Object[0]);
                                                        }
                                                    } else {
                                                        throw LIZJ(annotation2.toString(), new Object[0]);
                                                    }
                                                } else {
                                                    throw LIZJ("Path", new Object[0]);
                                                }
                                                if (abstractC1291580jbd == null) {
                                                    i4++;
                                                    abstractC1291580jbd = c1291530jbY;
                                                    i5 = 1;
                                                    i2 = 0;
                                                } else {
                                                    throw LIZLLL(i3, "Multiple Retrofit annotations found, only one allowed.", new Object[0]);
                                                }
                                            }
                                            if (abstractC1291580jbd != null) {
                                                abstractC1291580jbdArr[i3] = abstractC1291580jbd;
                                                i3++;
                                                i = 1;
                                            } else {
                                                throw LIZLLL(i3, "No Retrofit annotation found.", new Object[i2]);
                                            }
                                        } else {
                                            throw LIZLLL(i3, "No Retrofit annotation found.", new Object[i2]);
                                        }
                                    } else {
                                        Object[] objArr3 = new Object[1];
                                        objArr3[i2] = type;
                                        throw LIZLLL(i3, "Parameter type must not include a type variable or wildcard: %s", objArr3);
                                    }
                                }
                                if (this.LJIILJJIL == null && !this.LJIIJ && this.LJIILLIIL == 0) {
                                    Object[] objArr4 = new Object[i];
                                    objArr4[i2] = this.LJIIJJI;
                                    throw LIZIZ("Missing either @%s URL or @Url parameter.", null, objArr4);
                                }
                                boolean z = this.LJIILIIL;
                                if (!z) {
                                    if (!this.LJIIL && this.LJIIIIZZ) {
                                        throw LIZIZ("Non-body HTTP method cannot contain @Body.", null, new Object[i2]);
                                    }
                                } else if (z && !this.LJII) {
                                    throw LIZIZ("Form-encode method must contain at least one @Field.", null, new Object[i2]);
                                }
                                return new C12Z5(this);
                            }
                            throw LIZIZ("HTTP method annotation is required (e.g., @GET, @POST, etc.).", null, new Object[0]);
                        }
                        throw LIZIZ("uplink request must need service id, contact wupanjie.flying", null, new Object[0]);
                    } catch (RuntimeException e2) {
                        CatcherTrace.reportThrowable(e2, "c.b.a.li.int.se.upl3.ServiceMethod$Builder", "createCallAdapter", "java/lang/RuntimeException", ProfileManager.VERSION);
                        throw LIZIZ("Unable to create call adapter for %s", e2, genericReturnType);
                    }
                }
                throw LIZIZ("Uplink Service only support Observable", null, new Object[0]);
            }
            throw LIZIZ("Service methods cannot return void.", null, new Object[0]);
        }
        throw LIZIZ("Method return type must not include a type variable or wildcard: %s", null, genericReturnType);
    }

    public C19877512jC(Retrofit retrofit, Method method) {
        this.LIZ = retrofit;
        this.LIZIZ = method;
        this.LIZJ = method.getAnnotations();
        this.LJ = method.getGenericParameterTypes();
        this.LIZLLL = method.getParameterAnnotations();
    }

    public final RuntimeException LIZJ(String str, Object... objArr) {
        StringBuilder sb = StringBuilderCache.get();
        sb.append("uplink not support annotation: ");
        sb.append(str);
        return LIZIZ(StringBuilderCache.release(sb), null, objArr);
    }

    public final RuntimeException LIZLLL(int i, String str, Object... objArr) {
        StringBuilder sb = StringBuilderCache.get();
        sb.append(str);
        sb.append(" (parameter #");
        sb.append(i + 1);
        sb.append(")");
        return LIZIZ(StringBuilderCache.release(sb), null, objArr);
    }

    public final RuntimeException LIZIZ(String str, Throwable th, Object... objArr) {
        String str2 = String.format(str, objArr);
        StringBuilder sb = StringBuilderCache.get();
        sb.append(str2);
        sb.append("\n    for method ");
        sb.append(this.LIZIZ.getDeclaringClass().getSimpleName());
        sb.append(".");
        sb.append(this.LIZIZ.getName());
        return new IllegalArgumentException(StringBuilderCache.release(sb), th);
    }

    public final void LJ(String str, String str2, boolean z) {
        String str3 = this.LJIIJJI;
        Matcher matcher = null;
        if (str3 == null) {
            this.LJIIJJI = str;
            try {
                Matcher matcher2 = C12Z5.LJIILJJIL.matcher(str);
                if (matcher2 != null && matcher2.find()) {
                    matcher2.group(1);
                }
            } catch (Exception e) {
                CatcherTrace.reportThrowable(e, "c.b.a.li.int.se.upl3.ServiceMethod", "parseMethodParameters", "java/lang/Exception", ProfileManager.VERSION);
            }
            this.LJIIL = z;
            if (str2.isEmpty()) {
                return;
            }
            int iIndexOf = str2.indexOf(63);
            if (iIndexOf != -1 && iIndexOf < str2.length() - 1) {
                String strSubstring = str2.substring(iIndexOf + 1);
                try {
                    Matcher matcher3 = C12Z5.LJIILJJIL.matcher(strSubstring);
                    if (matcher3 != null && matcher3.find()) {
                        throw LIZIZ("URL query string \"%s\" must not have replace block. For dynamic query parameters use @Query.", null, strSubstring);
                    }
                } catch (Exception e2) {
                    CatcherTrace.reportThrowable(e2, "c.b.a.li.int.se.upl3.ServiceMethod$Builder", "parseHttpMethodAndPath", "java/lang/Exception", ProfileManager.VERSION);
                }
            }
            this.LJIILJJIL = str2;
            try {
                matcher = C12Z5.LJIILJJIL.matcher(str2);
            } catch (Exception e3) {
                CatcherTrace.reportThrowable(e3, "c.b.a.li.int.se.upl3.ServiceMethod", "parsePathParameters", "java/lang/Exception", ProfileManager.VERSION);
            }
            LinkedHashSet linkedHashSet = new LinkedHashSet();
            if (matcher != null) {
                while (matcher.find()) {
                    linkedHashSet.add(matcher.group(1));
                }
                return;
            }
            return;
        }
        throw LIZIZ("Only one HTTP method is allowed. Found: %s and %s.", null, str3, str);
    }
}

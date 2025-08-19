package androidx.collection;

import kotlin.Unit;
import kotlin.jvm.functions.Function1;
import kotlin.jvm.functions.Function2;
import kotlin.jvm.functions.Function4;
import kotlin.jvm.internal.Intrinsics;
import kotlin.jvm.internal.Lambda;

/* loaded from: classes.dex */
public final class LruCacheKt {

    /* renamed from: androidx.collection.LruCacheKt$lruCache$2, reason: invalid class name */
    public static final class AnonymousClass2 extends Lambda implements Function1 {
        public static final AnonymousClass2 INSTANCE = new AnonymousClass2();

        public AnonymousClass2() {
            super(1);
        }

        @Override // kotlin.jvm.functions.Function1
        public final Object invoke(Object it) {
            Intrinsics.checkNotNullParameter(it, "it");
            return null;
        }
    }

    /* renamed from: androidx.collection.LruCacheKt$lruCache$1, reason: invalid class name */
    /* loaded from: classes45.dex */
    public static final class AnonymousClass1 extends Lambda implements Function2 {
        public static final AnonymousClass1 INSTANCE = new AnonymousClass1();

        public AnonymousClass1() {
            super(2);
        }

        @Override // kotlin.jvm.functions.Function2
        public /* bridge */ /* synthetic */ Object invoke(Object obj, Object obj2) {
            Intrinsics.checkNotNullParameter(obj, "<anonymous parameter 0>");
            Intrinsics.checkNotNullParameter(obj2, "<anonymous parameter 1>");
            return 1;
        }
    }

    /* renamed from: androidx.collection.LruCacheKt$lruCache$3, reason: invalid class name */
    /* loaded from: classes32.dex */
    public static final class AnonymousClass3 extends Lambda implements Function4 {
        public static final AnonymousClass3 INSTANCE = new AnonymousClass3();

        public AnonymousClass3() {
            super(4);
        }

        @Override // kotlin.jvm.functions.Function4
        public /* bridge */ /* synthetic */ Object invoke(Object obj, Object obj2, Object obj3, Object obj4) {
            ((Boolean) obj).booleanValue();
            Intrinsics.checkNotNullParameter(obj2, "<anonymous parameter 1>");
            Intrinsics.checkNotNullParameter(obj3, "<anonymous parameter 2>");
            return Unit.INSTANCE;
        }
    }

    public static final <K, V> RenamedLruCache<K, V> lruCache(int i, final Function2<? super K, ? super V, Integer> sizeOf, final Function1<? super K, ? extends V> create, final Function4<? super Boolean, ? super K, ? super V, ? super V, Unit> onEntryRemoved) {
        Intrinsics.checkNotNullParameter(sizeOf, "sizeOf");
        Intrinsics.checkNotNullParameter(create, "create");
        Intrinsics.checkNotNullParameter(onEntryRemoved, "onEntryRemoved");
        return new RenamedLruCache<K, V>(i) { // from class: androidx.collection.LruCacheKt.lruCache.4
            @Override // androidx.collection.RenamedLruCache
            public V create(K key) {
                Intrinsics.checkNotNullParameter(key, "key");
                return create.invoke(key);
            }

            @Override // androidx.collection.RenamedLruCache
            public int sizeOf(K key, V value) {
                Intrinsics.checkNotNullParameter(key, "key");
                Intrinsics.checkNotNullParameter(value, "value");
                return sizeOf.invoke(key, value).intValue();
            }

            @Override // androidx.collection.RenamedLruCache
            public void entryRemoved(boolean z, K key, V oldValue, V v) {
                Intrinsics.checkNotNullParameter(key, "key");
                Intrinsics.checkNotNullParameter(oldValue, "oldValue");
                onEntryRemoved.invoke(Boolean.valueOf(z), key, oldValue, v);
            }
        };
    }
}

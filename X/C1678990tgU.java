package X;

import X.InterfaceC1673010tWq;
import android.content.Intent;
import android.os.Bundle;
import androidx.appcompat.app.AppCompatActivity;
import androidx.lifecycle.Lifecycle;
import androidx.lifecycle.LifecycleOwner;
import androidx.lifecycle.OnLifecycleEvent;
import com.ss.android.ugc.aweme.ByteXGenericLifecycleObserver;
import kotlin.jvm.internal.Intrinsics;
import kotlin.properties.ReadWriteProperty;
import kotlin.reflect.KProperty;

/* renamed from: X.0tgU, reason: invalid class name and case insensitive filesystem */
/* loaded from: classes28.dex */
public final class C1678990tgU<T extends InterfaceC1673010tWq> implements ReadWriteProperty<AppCompatActivity, T>, ByteXGenericLifecycleObserver {
    public T a;
    public final Class<T> b;

    @Override // androidx.lifecycle.LifecycleEventObserver
    public final void onStateChanged(LifecycleOwner lifecycleOwner, Lifecycle.Event event) {
        if (event == Lifecycle.Event.ON_DESTROY) {
            onDestroy();
        }
    }

    @OnLifecycleEvent(Lifecycle.Event.ON_DESTROY)
    public final void onDestroy() {
        T t2 = this.a;
        if (t2 != null) {
            t2.clearSingleton();
        }
    }

    public C1678990tgU(Class<T> clazz) {
        Intrinsics.checkNotNullParameter(clazz, "clazz");
        this.b = clazz;
    }

    @Override // kotlin.properties.ReadWriteProperty, kotlin.properties.ReadOnlyProperty
    /* renamed from: LIZ, reason: merged with bridge method [inline-methods] */
    public final T getValue(AppCompatActivity thisRef, KProperty<?> property) throws Exception {
        Intrinsics.checkNotNullParameter(thisRef, "thisRef");
        Intrinsics.checkNotNullParameter(property, "property");
        thisRef.getLifecycle().addObserver(this);
        T t2 = this.a;
        if (t2 != null) {
            Bundle originBundle = t2.getOriginBundle();
            Intent intent = thisRef.getIntent();
            Intrinsics.checkNotNullExpressionValue(intent, "thisRef.intent");
            if (Intrinsics.areEqual(originBundle, intent.getExtras())) {
                return t2;
            }
        }
        if (thisRef.getIntent() != null) {
            Class<T> clazz = this.b;
            Intrinsics.checkNotNullParameter(clazz, "clazz");
            Class clsLIZ = C1679000tgV.LIZ(clazz);
            Object obj = clsLIZ.getDeclaredField("Companion").get(clsLIZ);
            if (obj != null) {
                Intent intent2 = thisRef.getIntent();
                Intrinsics.checkNotNullExpressionValue(intent2, "thisRef.intent");
                return (T) ((InterfaceC1332450kfY) obj).LIZ(intent2.getExtras());
            }
            throw new NullPointerException("null cannot be cast to non-null type com.bytedance.android.page_params.base.IPageDataStaticProxy<T>");
        }
        throw new Exception("must use page data after create");
    }

    @Override // kotlin.properties.ReadWriteProperty
    public final void setValue(AppCompatActivity thisRef, KProperty property, Object obj) {
        T value = (T) obj;
        Intrinsics.checkNotNullParameter(thisRef, "thisRef");
        Intrinsics.checkNotNullParameter(property, "property");
        Intrinsics.checkNotNullParameter(value, "value");
        this.a = value;
    }
}

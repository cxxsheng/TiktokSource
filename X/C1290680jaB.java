package X;

import androidx.lifecycle.MutableLiveData;
import androidx.lifecycle.SavedStateHandle;
import kotlin.jvm.internal.Intrinsics;
import kotlinx.coroutines.flow.MutableStateFlow;

/* renamed from: X.0jaB, reason: invalid class name and case insensitive filesystem */
/* loaded from: classes21.dex */
public final class C1290680jaB<T> extends MutableLiveData<T> {
    public final String a;
    public SavedStateHandle b;

    @Override // androidx.lifecycle.MutableLiveData, androidx.lifecycle.LiveData
    public final void setValue(T t2) {
        SavedStateHandle savedStateHandle = this.b;
        if (savedStateHandle != null) {
            savedStateHandle.LIZ.put(this.a, t2);
            MutableStateFlow<Object> mutableStateFlow = savedStateHandle.LIZLLL.get(this.a);
            if (mutableStateFlow != null) {
                mutableStateFlow.setValue(t2);
            }
        }
        super.setValue(t2);
    }

    public C1290680jaB(SavedStateHandle savedStateHandle, String key) {
        Intrinsics.checkNotNullParameter(key, "key");
        this.a = key;
        this.b = savedStateHandle;
    }

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public C1290680jaB(SavedStateHandle savedStateHandle, String key, T t2) {
        super(t2);
        Intrinsics.checkNotNullParameter(key, "key");
        this.a = key;
        this.b = savedStateHandle;
    }
}

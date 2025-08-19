package com.bytedance.android.livesdk.drawsomething.proto;

import com.squareup.wire.FieldEncoding;
import com.squareup.wire.Message;
import com.squareup.wire.ProtoAdapter;
import com.squareup.wire.ProtoReader;
import com.squareup.wire.ProtoWriter;
import com.squareup.wire.WireField;
import com.squareup.wire.internal.Internal;
import okio.ByteString;

/* loaded from: classes49.dex */
public final class DrawingExtra extends Message<DrawingExtra, Builder> {
    public static final ProtoAdapter<DrawingExtra> ADAPTER = new ProtoAdapter_DrawingExtra();
    public static final long serialVersionUID = 0;

    @WireField(adapter = "com.squareup.wire.ProtoAdapter#STRING", tag = 2)
    public final String answer;

    @WireField(adapter = "com.squareup.wire.ProtoAdapter#STRING", tag = 1)
    public final String hint;

    public static final class ProtoAdapter_DrawingExtra extends ProtoAdapter<DrawingExtra> {
        public ProtoAdapter_DrawingExtra() {
            super(FieldEncoding.LENGTH_DELIMITED, DrawingExtra.class);
        }

        @Override // com.squareup.wire.ProtoAdapter
        public DrawingExtra redact(DrawingExtra drawingExtra) {
            Builder builderNewBuilder = drawingExtra.newBuilder();
            builderNewBuilder.clearUnknownFields();
            return builderNewBuilder.build();
        }

        @Override // com.squareup.wire.ProtoAdapter
        public int encodedSize(DrawingExtra drawingExtra) {
            int iEncodedSizeWithTag;
            String str = drawingExtra.hint;
            int iEncodedSizeWithTag2 = 0;
            if (str != null) {
                iEncodedSizeWithTag = ProtoAdapter.STRING.encodedSizeWithTag(1, str);
            } else {
                iEncodedSizeWithTag = 0;
            }
            String str2 = drawingExtra.answer;
            if (str2 != null) {
                iEncodedSizeWithTag2 = ProtoAdapter.STRING.encodedSizeWithTag(2, str2);
            }
            return iEncodedSizeWithTag + iEncodedSizeWithTag2 + drawingExtra.unknownFields().size();
        }

        /* JADX WARN: Can't rename method to resolve collision */
        @Override // com.squareup.wire.ProtoAdapter
        public DrawingExtra decode(ProtoReader protoReader) {
            Builder builder = new Builder();
            long jBeginMessage = protoReader.beginMessage();
            while (true) {
                int iNextTag = protoReader.nextTag();
                if (iNextTag != -1) {
                    if (iNextTag != 1) {
                        if (iNextTag != 2) {
                            FieldEncoding fieldEncodingPeekFieldEncoding = protoReader.peekFieldEncoding();
                            builder.addUnknownField(iNextTag, fieldEncodingPeekFieldEncoding, fieldEncodingPeekFieldEncoding.rawProtoAdapter().decode(protoReader));
                        } else {
                            builder.answer(ProtoAdapter.STRING.decode(protoReader));
                        }
                    } else {
                        builder.hint(ProtoAdapter.STRING.decode(protoReader));
                    }
                } else {
                    protoReader.endMessage(jBeginMessage);
                    return builder.build();
                }
            }
        }

        @Override // com.squareup.wire.ProtoAdapter
        public void encode(ProtoWriter protoWriter, DrawingExtra drawingExtra) {
            String str = drawingExtra.hint;
            if (str != null) {
                ProtoAdapter.STRING.encodeWithTag(protoWriter, 1, str);
            }
            String str2 = drawingExtra.answer;
            if (str2 != null) {
                ProtoAdapter.STRING.encodeWithTag(protoWriter, 2, str2);
            }
            protoWriter.writeBytes(drawingExtra.unknownFields());
        }
    }

    public static final class Builder extends Message.Builder<DrawingExtra, Builder> {
        public String answer;
        public String hint;

        @Override // com.squareup.wire.Message.Builder
        public DrawingExtra build() {
            return new DrawingExtra(this.hint, this.answer, buildUnknownFields());
        }

        public Builder answer(String str) {
            this.answer = str;
            return this;
        }

        public Builder hint(String str) {
            this.hint = str;
            return this;
        }
    }

    @Override // com.squareup.wire.Message
    public Builder newBuilder() {
        Builder builder = new Builder();
        builder.hint = this.hint;
        builder.answer = this.answer;
        builder.addUnknownFields(unknownFields());
        return builder;
    }

    public int hashCode() {
        int iHashCode;
        int i = this.hashCode;
        if (i == 0) {
            int iHashCode2 = unknownFields().hashCode() * 37;
            String str = this.hint;
            int iHashCode3 = 0;
            if (str != null) {
                iHashCode = str.hashCode();
            } else {
                iHashCode = 0;
            }
            int i2 = (iHashCode2 + iHashCode) * 37;
            String str2 = this.answer;
            if (str2 != null) {
                iHashCode3 = str2.hashCode();
            }
            int i3 = i2 + iHashCode3;
            this.hashCode = i3;
            return i3;
        }
        return i;
    }

    @Override // com.squareup.wire.Message
    public String toString() {
        StringBuilder sb = new StringBuilder();
        if (this.hint != null) {
            sb.append(", hint=");
            sb.append(this.hint);
        }
        if (this.answer != null) {
            sb.append(", answer=");
            sb.append(this.answer);
        }
        sb.replace(0, 2, "DrawingExtra{");
        sb.append('}');
        return sb.toString();
    }

    public boolean equals(Object obj) {
        if (obj == this) {
            return true;
        }
        if (!(obj instanceof DrawingExtra)) {
            return false;
        }
        DrawingExtra drawingExtra = (DrawingExtra) obj;
        if (unknownFields().equals(drawingExtra.unknownFields()) && Internal.equals(this.hint, drawingExtra.hint) && Internal.equals(this.answer, drawingExtra.answer)) {
            return true;
        }
        return false;
    }

    public DrawingExtra(String str, String str2) {
        this(str, str2, ByteString.EMPTY);
    }

    public DrawingExtra(String str, String str2, ByteString byteString) {
        super(ADAPTER, byteString);
        this.hint = str;
        this.answer = str2;
    }
}
